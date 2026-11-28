package com.paytmbank.walletnew.passbook.toll_kotlin.imported;

import Ac.HicDZW;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import com.paytm.utility.permission.JQAVH;
import com.paytm.utility.permission.VVpVRy;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.GOEop;
import com.paytmbank.walletnew.HpuKe;
import com.paytmbank.walletnew.IN53Wicu;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.LzJQZf;
import com.paytmbank.walletnew.MOQYNQe;
import com.paytmbank.walletnew.R4Fn7SA;
import com.paytmbank.walletnew.UpCEL;
import com.paytmbank.walletnew.VxC6IxVA;
import com.paytmbank.walletnew.XmPz73u;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.passbook.base.BaseActivity;
import com.paytmbank.walletnew.passbook.toll_kotlin.imported.PassageHistoryDetail;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.passbook.utility.PassbookAppUtils;
import fc6oya3h.RFQ3AA8;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;
import net.one97.storefront.utils.SFConstants;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u0000 \\2\u00020\u0001:\u0001]B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J!\u0010\u0015\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\u000eJ\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u0019\u0010\u0018\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010\u001d\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0018\u0010!\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010#R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010-\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010+R\u0018\u0010.\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010+R\u0018\u00100\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010+R\u0018\u00102\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010+R\u0018\u00104\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010+R\u0018\u00105\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010+R\u0018\u00107\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010+R\u0018\u0010;\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010=\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010:R\u0018\u0010@\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010?R\u0018\u0010C\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010G\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u001e\u0010L\u001a\n\u0018\u00010Hj\u0004\u0018\u0001`I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\"\u0010S\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\"\u0010W\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010N\u001a\u0004\bU\u0010P\"\u0004\bV\u0010RR\"\u0010[\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010N\u001a\u0004\bY\u0010P\"\u0004\bZ\u0010R¨\u0006^"}, d2 = {"Lcom/paytmbank/walletnew/passbook/toll_kotlin/imported/PassageHistoryDetail;", "Lcom/paytmbank/walletnew/passbook/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "shareText", "Landroid/view/View;", SFConstants.VIEW, "nimiGA", "(Ljava/lang/String;Landroid/view/View;)V", "Landroid/graphics/Bitmap;", "viewToBitmap", "(Landroid/view/View;)Landroid/graphics/Bitmap;", "h", "fdmP9GD", "i2VlO", "njNibPNp", "xnFvJEz", "plazaName", "xINpNt2d", "(Ljava/lang/String;)Ljava/lang/String;", "transactionstatus", "txnTypeApp", "msg", "vo5p9AUA", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/paytmbank/walletnew/XmPz73u;", "Lcom/paytmbank/walletnew/XmPz73u;", "mPassagehistoryEntry", "Lcom/paytmbank/walletnew/HpuKe;", "Lcom/paytmbank/walletnew/HpuKe;", "mPassagehistoryEntryfromPassbook", "Landroidx/appcompat/widget/Toolbar;", "gmzPK", "Landroidx/appcompat/widget/Toolbar;", "actionbar", "Landroid/widget/TextView;", "zYD7SXW6", "Landroid/widget/TextView;", SFAsyncDataSourceManager.DESTINATION_HEADER, "mAmount", "mStatusText", "vskcqLTQ", "mPlazaName", "pz7TsV", "mTolltagNo", "dNE3s", "mRegNo", "mDate", "zigsCJW", "mLane", "Landroid/widget/ImageView;", "ca3iT", "Landroid/widget/ImageView;", "logo", "bBHqyf", "mStatusIcon", "Landroid/widget/ScrollView;", "Landroid/widget/ScrollView;", "mShareScreen", "cOkM2", "Landroid/view/View;", "mParentLayout", "Landroid/widget/Button;", "sRtu3PUY", "Landroid/widget/Button;", "mNeddHelpBtn", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRPaytmBankDataModel;", "ytgMq", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "passedData", "lw3QOa", "Ljava/lang/String;", "getSTATUS_SUCCESS", "()Ljava/lang/String;", "setSTATUS_SUCCESS", "(Ljava/lang/String;)V", "STATUS_SUCCESS", "qLTwSRg", "getSTATUS_PENDING", "setSTATUS_PENDING", "STATUS_PENDING", "kEFka3", "getSTATUS_FAILURE", "setSTATUS_FAILURE", "STATUS_FAILURE", "nhkrxQ", "MY3jR", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PassageHistoryDetail extends BaseActivity {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public ImageView mStatusIcon;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public View mParentLayout;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public ImageView logo;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public TextView mRegNo;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public TextView mStatusText;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public Toolbar actionbar;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public TextView mDate;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public XmPz73u mPassagehistoryEntry;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public TextView mTolltagNo;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public Button mNeddHelpBtn;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public HpuKe mPassagehistoryEntryfromPassbook;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public TextView mPlazaName;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public TextView mAmount;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public ScrollView mShareScreen;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public PBNetworkDataModel passedData;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public TextView header;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public TextView mLane;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public String STATUS_SUCCESS = "SUCCESS";

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public String STATUS_PENDING = "PENDING";

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public String STATUS_FAILURE = "FAILURE";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends JQAVH {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ View eLbhX59K;

        public AAnYcst(String str, View view) {
            this.aXYSYCVY = str;
            this.eLbhX59K = view;
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onDenied(Context context, ArrayList arrayList) {
            super.onDenied(context, arrayList);
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onGranted(Context context, ArrayList arrayList) {
            if (arrayList == null || arrayList.size() <= 0 || !Intrinsics.areEqual(arrayList.get(0), "android.permission.WRITE_EXTERNAL_STORAGE")) {
                return;
            }
            PassageHistoryDetail.this.njNibPNp(this.aXYSYCVY, this.eLbhX59K);
        }
    }

    public static final void gmzPK(PassageHistoryDetail passageHistoryDetail, View view) {
        Intent intentOpenAJRCSTOrderIssuesClassForToll = PassbookHelper.getImplListener().openAJRCSTOrderIssuesClassForToll(passageHistoryDetail, passageHistoryDetail.passedData);
        if (intentOpenAJRCSTOrderIssuesClassForToll != null) {
            intentOpenAJRCSTOrderIssuesClassForToll.putExtra("is_from_passbook", true);
            intentOpenAJRCSTOrderIssuesClassForToll.setFlags(67108864);
            passageHistoryDetail.startActivity(intentOpenAJRCSTOrderIssuesClassForToll);
        }
    }

    public static final void ldrPnFf5(PassageHistoryDetail passageHistoryDetail, View view) {
        String string = passageHistoryDetail.getString(KOcix7AQ.wallet_passbook_your_tool_recipt);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        passageHistoryDetail.nimiGA(string, passageHistoryDetail.mParentLayout);
    }

    public static final void z4RQA(PassageHistoryDetail passageHistoryDetail, View view) {
        passageHistoryDetail.finish();
    }

    public final void fdmP9GD() {
        Toolbar toolbar = (Toolbar) findViewById(IN53Wicu.toolbar_psg_dtl);
        this.actionbar = toolbar;
        ImageView imageView = toolbar != null ? (ImageView) toolbar.findViewById(IN53Wicu.back_arrow) : null;
        Toolbar toolbar2 = this.actionbar;
        this.header = toolbar2 != null ? (TextView) toolbar2.findViewById(IN53Wicu.header_psg_dtl) : null;
        Toolbar toolbar3 = this.actionbar;
        ImageView imageView2 = toolbar3 != null ? (ImageView) toolbar3.findViewById(IN53Wicu.share) : null;
        TextView textView = this.header;
        if (textView != null) {
            textView.setText(KOcix7AQ.wallet_passbook_label);
        }
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: j9.AAnYcst
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PassageHistoryDetail.z4RQA(this.njNibPNp, view);
                }
            });
        }
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: j9.RFQ3AA8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PassageHistoryDetail.ldrPnFf5(this.njNibPNp, view);
                }
            });
        }
    }

    public final void h() {
        HashMap map = new HashMap();
        map.put("event_category", "wallet_toll_detail");
        map.put("event_action", "share_button_clicked");
        map.put("screenName", "paid for toll tag screen");
        map.put("vertical_name", "WALLET");
        LzJQZf.aXYSYCVY("custom_event", map, getApplicationContext());
    }

    public final void i2VlO() {
        fdmP9GD();
        this.mParentLayout = findViewById(IN53Wicu.parent_toll_psg_list_item);
        this.mShareScreen = (ScrollView) findViewById(IN53Wicu.detailscroll);
        this.mAmount = (TextView) findViewById(IN53Wicu.psg_hstry_txt1);
        this.mStatusText = (TextView) findViewById(IN53Wicu.psg_hstry_txt3);
        this.mPlazaName = (TextView) findViewById(IN53Wicu.psg_hstry_txt4);
        this.mRegNo = (TextView) findViewById(IN53Wicu.psg_hstry_txt5);
        this.mTolltagNo = (TextView) findViewById(IN53Wicu.psg_hstry_txn6);
        this.mLane = (TextView) findViewById(IN53Wicu.psg_hstry_txn7);
        this.mDate = (TextView) findViewById(IN53Wicu.psg_hstry_txn8);
        this.logo = (ImageView) findViewById(IN53Wicu.txn_type_icon_icon_bg_psbk_dtl);
        this.mStatusIcon = (ImageView) findViewById(IN53Wicu.status_symbol_iv);
        Button button = (Button) findViewById(IN53Wicu.need_help_psbk_dtl);
        this.mNeddHelpBtn = button;
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: j9.MY3jR
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PassageHistoryDetail.gmzPK(this.njNibPNp, view);
                }
            });
        }
        xnFvJEz();
    }

    public final void nimiGA(String shareText, View view) {
        Intrinsics.checkNotNullParameter(shareText, "shareText");
        h();
        if (PassbookAppUtils.isVersionQAndAbove()) {
            njNibPNp(shareText, view);
        } else {
            VVpVRy.osx7Pl0E(this, "android.permission.WRITE_EXTERNAL_STORAGE", VVpVRy.MY3jR.FILE, "Passbook", getLocalClassName(), "", new AAnYcst(shareText, view));
        }
    }

    public final void njNibPNp(String shareText, View view) {
        try {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("image/png");
            intent.putExtra("android.intent.extra.SUBJECT", getString(KOcix7AQ.wallet_passbook_post_payment_share_subject));
            intent.putExtra("android.intent.extra.TEXT", shareText);
            Uri uriFromBitmapLegacyOrQ = PassbookAppUtils.getUriFromBitmapLegacyOrQ(this, viewToBitmap(view));
            if (uriFromBitmapLegacyOrQ == null) {
                return;
            }
            intent.putExtra("android.intent.extra.STREAM", uriFromBitmapLegacyOrQ);
            Intent intentCreateChooser = Intent.createChooser(intent, getString(KOcix7AQ.wallet_passbook_post_payment_share_title));
            Intrinsics.checkNotNullExpressionValue(intentCreateChooser, "createChooser(...)");
            if (intentCreateChooser.resolveActivity(getPackageManager()) != null) {
                startActivity(intentCreateChooser);
            } else {
                Toast.makeText(this, getString(KOcix7AQ.wallet_passbook_no_app_found), 1).show();
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.paytmbank.walletnew.passbook.base.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(UpCEL.wallet_pass_activity_passsage_detail);
        R4Fn7SA.eszJ2B0a.aXYSYCVY(this, RFQ3AA8.eLbhX59K(this, GOEop.app_theme_color), true);
        PBNetworkDataModel pBNetworkDataModel = (PBNetworkDataModel) getIntent().getSerializableExtra("passageHistoryModel");
        this.passedData = pBNetworkDataModel;
        if (pBNetworkDataModel instanceof XmPz73u) {
            this.mPassagehistoryEntry = pBNetworkDataModel != null ? (XmPz73u) pBNetworkDataModel : null;
        } else if (pBNetworkDataModel instanceof HpuKe) {
            this.mPassagehistoryEntryfromPassbook = pBNetworkDataModel != null ? (HpuKe) pBNetworkDataModel : null;
        }
        i2VlO();
    }

    public final Bitmap viewToBitmap(View view) {
        Intrinsics.checkNotNull(view);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        view.draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    public final void vo5p9AUA(String transactionstatus, String txnTypeApp, String msg) {
        if (TextUtils.isEmpty(transactionstatus)) {
            return;
        }
        if (StringsKt.equals(transactionstatus, this.STATUS_SUCCESS, true)) {
            ImageView imageView = this.mStatusIcon;
            Intrinsics.checkNotNull(imageView);
            imageView.setImageDrawable(RFQ3AA8.osx7Pl0E(this, VxC6IxVA.wallet_pass_payment_done_00048));
            if (StringsKt.equals(SFMiYa.DEBIT_BANK, txnTypeApp, true)) {
                TextView textView = this.mStatusText;
                if (textView != null) {
                    textView.setText(getString(KOcix7AQ.wallet_passbook_paid_successfully_to));
                    return;
                }
                return;
            }
            TextView textView2 = this.mStatusText;
            if (textView2 != null) {
                textView2.setText(msg + " " + getString(KOcix7AQ.wallet_passbook_at));
                return;
            }
            return;
        }
        if (StringsKt.equals(transactionstatus, this.STATUS_PENDING, true)) {
            ImageView imageView2 = this.mStatusIcon;
            Intrinsics.checkNotNull(imageView2);
            imageView2.setImageDrawable(RFQ3AA8.osx7Pl0E(this, VxC6IxVA.wallet_pass_group_3_copy));
            if (StringsKt.equals(SFMiYa.CREDIT_BANK, txnTypeApp, true)) {
                TextView textView3 = this.mStatusText;
                if (textView3 != null) {
                    textView3.setText(getString(KOcix7AQ.wallet_passbook_toll_status_subhead_refund_pending_msg));
                    return;
                }
                return;
            }
            TextView textView4 = this.mStatusText;
            if (textView4 != null) {
                textView4.setText(getString(KOcix7AQ.wallet_passbook_toll_status_subhead_pending_msg));
                return;
            }
            return;
        }
        if (!StringsKt.equals(transactionstatus, this.STATUS_FAILURE, true)) {
            ImageView imageView3 = this.mStatusIcon;
            Intrinsics.checkNotNull(imageView3);
            imageView3.setImageDrawable(RFQ3AA8.osx7Pl0E(this, VxC6IxVA.wallet_pass_payment_done_00048));
            return;
        }
        ImageView imageView4 = this.mStatusIcon;
        Intrinsics.checkNotNull(imageView4);
        imageView4.setImageDrawable(RFQ3AA8.osx7Pl0E(this, VxC6IxVA.wallet_pass_ic_failed));
        if (StringsKt.equals(SFMiYa.CREDIT_BANK, txnTypeApp, true)) {
            TextView textView5 = this.mStatusText;
            if (textView5 != null) {
                textView5.setText(getString(KOcix7AQ.wallet_passbook_toll_status_subhead_refund_fail_msg));
                return;
            }
            return;
        }
        TextView textView6 = this.mStatusText;
        if (textView6 != null) {
            textView6.setText(getString(KOcix7AQ.wallet_passbook_toll_status_subhead_fail_msg));
        }
    }

    public final String xINpNt2d(String plazaName) {
        if (TextUtils.isEmpty(plazaName)) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = getString(KOcix7AQ.wallet_passbook_paid_at);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{getString(KOcix7AQ.wallet_passbook_toll)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String string2 = getString(KOcix7AQ.wallet_passbook_paid_at);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String str2 = String.format(string2, Arrays.copyOf(new Object[]{plazaName}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    public final void xnFvJEz() {
        String plazaName;
        String plazaName2;
        try {
            XmPz73u xmPz73u = this.mPassagehistoryEntry;
            if (xmPz73u != null) {
                Intrinsics.checkNotNull(xmPz73u);
                if (TextUtils.isEmpty(xmPz73u.getPlazaName())) {
                    XmPz73u xmPz73u2 = this.mPassagehistoryEntry;
                    Intrinsics.checkNotNull(xmPz73u2);
                    if (TextUtils.isEmpty(xmPz73u2.getPlazaId())) {
                        XmPz73u xmPz73u3 = this.mPassagehistoryEntry;
                        Intrinsics.checkNotNull(xmPz73u3);
                        plazaName2 = xINpNt2d(xmPz73u3.getPlazaId());
                    } else {
                        plazaName2 = getString(KOcix7AQ.wallet_passbook_toll);
                        Intrinsics.checkNotNull(plazaName2);
                    }
                } else {
                    XmPz73u xmPz73u4 = this.mPassagehistoryEntry;
                    Intrinsics.checkNotNull(xmPz73u4);
                    plazaName2 = xmPz73u4.getPlazaName();
                }
                TextView textView = this.header;
                if (textView != null) {
                    XmPz73u xmPz73u5 = this.mPassagehistoryEntry;
                    Intrinsics.checkNotNull(xmPz73u5);
                    textView.setText(xmPz73u5.getNarration());
                }
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String string = getString(KOcix7AQ.wallet_passbook_recharge_rs);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                XmPz73u xmPz73u6 = this.mPassagehistoryEntry;
                Intrinsics.checkNotNull(xmPz73u6);
                String str = String.format(string, Arrays.copyOf(new Object[]{xmPz73u6.getTxnAmount()}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                TextView textView2 = this.mAmount;
                if (textView2 != null) {
                    textView2.setText(str);
                }
                TextView textView3 = this.mPlazaName;
                if (textView3 != null) {
                    textView3.setText(plazaName2);
                }
                String string2 = getString(KOcix7AQ.wallet_passbook_toll_tag);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                XmPz73u xmPz73u7 = this.mPassagehistoryEntry;
                Intrinsics.checkNotNull(xmPz73u7);
                String str2 = String.format(string2, Arrays.copyOf(new Object[]{xmPz73u7.getTagId()}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                TextView textView4 = this.mTolltagNo;
                if (textView4 != null) {
                    textView4.setText(str2);
                }
                String string3 = getString(KOcix7AQ.wallet_passbook_veh_reg_no);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                XmPz73u xmPz73u8 = this.mPassagehistoryEntry;
                Intrinsics.checkNotNull(xmPz73u8);
                String str3 = String.format(string3, Arrays.copyOf(new Object[]{xmPz73u8.getVehicleRegNo()}, 1));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                TextView textView5 = this.mRegNo;
                if (textView5 != null) {
                    textView5.setText(str3);
                }
                XmPz73u xmPz73u9 = this.mPassagehistoryEntry;
                Intrinsics.checkNotNull(xmPz73u9);
                String strMK94T = Lx1jI.mK94T(xmPz73u9.getTxnDateTime(), "yyyy-MM-dd'T'HH:mm:ss", CJRConstants.TIME_FORMAT_PASSBOOK_ROW);
                Intrinsics.checkNotNullExpressionValue(strMK94T, "formatDate(...)");
                String string4 = getString(KOcix7AQ.wallet_passbook_lane_name);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                XmPz73u xmPz73u10 = this.mPassagehistoryEntry;
                Intrinsics.checkNotNull(xmPz73u10);
                String str4 = String.format(string4, Arrays.copyOf(new Object[]{xmPz73u10.getLaneName()}, 1));
                Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                String string5 = getString(KOcix7AQ.wallet_passbook_toll_txn_id);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                XmPz73u xmPz73u11 = this.mPassagehistoryEntry;
                Intrinsics.checkNotNull(xmPz73u11);
                String str5 = String.format(string5, Arrays.copyOf(new Object[]{xmPz73u11.getTxnId()}, 1));
                Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                String strTrimIndent = StringsKt.trimIndent("\n                    " + str4 + "\n                    " + str5 + "\n                    ");
                TextView textView6 = this.mLane;
                if (textView6 != null) {
                    textView6.setText(strTrimIndent);
                }
                TextView textView7 = this.mDate;
                if (textView7 != null) {
                    textView7.setText(strMK94T);
                }
                XmPz73u xmPz73u12 = this.mPassagehistoryEntry;
                Intrinsics.checkNotNull(xmPz73u12);
                String txnStatus = xmPz73u12.getTxnStatus();
                XmPz73u xmPz73u13 = this.mPassagehistoryEntry;
                Intrinsics.checkNotNull(xmPz73u13);
                String txnTypeApp = xmPz73u13.getTxnTypeApp();
                XmPz73u xmPz73u14 = this.mPassagehistoryEntry;
                Intrinsics.checkNotNull(xmPz73u14);
                vo5p9AUA(txnStatus, txnTypeApp, xmPz73u14.getNarration());
            } else {
                HpuKe hpuKe = this.mPassagehistoryEntryfromPassbook;
                if (hpuKe != null) {
                    Intrinsics.checkNotNull(hpuKe);
                    if (TextUtils.isEmpty(hpuKe.getPlazaName())) {
                        HpuKe hpuKe2 = this.mPassagehistoryEntryfromPassbook;
                        Intrinsics.checkNotNull(hpuKe2);
                        if (TextUtils.isEmpty(hpuKe2.getPlazaId())) {
                            HpuKe hpuKe3 = this.mPassagehistoryEntryfromPassbook;
                            Intrinsics.checkNotNull(hpuKe3);
                            plazaName = xINpNt2d(hpuKe3.getPlazaId());
                        } else {
                            plazaName = getString(KOcix7AQ.wallet_passbook_toll);
                            Intrinsics.checkNotNull(plazaName);
                        }
                    } else {
                        HpuKe hpuKe4 = this.mPassagehistoryEntryfromPassbook;
                        Intrinsics.checkNotNull(hpuKe4);
                        plazaName = hpuKe4.getPlazaName();
                    }
                    TextView textView8 = this.header;
                    if (textView8 != null) {
                        HpuKe hpuKe5 = this.mPassagehistoryEntryfromPassbook;
                        Intrinsics.checkNotNull(hpuKe5);
                        textView8.setText(hpuKe5.getNarration());
                    }
                    StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                    String string6 = getString(KOcix7AQ.wallet_passbook_recharge_rs);
                    Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                    HpuKe hpuKe6 = this.mPassagehistoryEntryfromPassbook;
                    Intrinsics.checkNotNull(hpuKe6);
                    String str6 = String.format(string6, Arrays.copyOf(new Object[]{hpuKe6.getTxnAmount()}, 1));
                    Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
                    TextView textView9 = this.mAmount;
                    if (textView9 != null) {
                        textView9.setText(str6);
                    }
                    TextView textView10 = this.mPlazaName;
                    if (textView10 != null) {
                        textView10.setText(plazaName);
                    }
                    String string7 = getString(KOcix7AQ.wallet_passbook_toll_tag);
                    Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                    HpuKe hpuKe7 = this.mPassagehistoryEntryfromPassbook;
                    Intrinsics.checkNotNull(hpuKe7);
                    String str7 = String.format(string7, Arrays.copyOf(new Object[]{hpuKe7.getTagId()}, 1));
                    Intrinsics.checkNotNullExpressionValue(str7, "format(...)");
                    TextView textView11 = this.mTolltagNo;
                    if (textView11 != null) {
                        textView11.setText(str7);
                    }
                    String string8 = getString(KOcix7AQ.wallet_passbook_veh_reg_no);
                    Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                    HpuKe hpuKe8 = this.mPassagehistoryEntryfromPassbook;
                    Intrinsics.checkNotNull(hpuKe8);
                    String str8 = String.format(string8, Arrays.copyOf(new Object[]{hpuKe8.getVehicleRegNo()}, 1));
                    Intrinsics.checkNotNullExpressionValue(str8, "format(...)");
                    TextView textView12 = this.mRegNo;
                    if (textView12 != null) {
                        textView12.setText(str8);
                    }
                    HpuKe hpuKe9 = this.mPassagehistoryEntryfromPassbook;
                    Intrinsics.checkNotNull(hpuKe9);
                    String strMK94T2 = Lx1jI.mK94T(hpuKe9.getTxnDateTime(), "yyyy-MM-dd'T'HH:mm:ss", CJRConstants.TIME_FORMAT_PASSBOOK_ROW);
                    Intrinsics.checkNotNullExpressionValue(strMK94T2, "formatDate(...)");
                    String string9 = getString(KOcix7AQ.wallet_passbook_lane_name);
                    Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                    HpuKe hpuKe10 = this.mPassagehistoryEntryfromPassbook;
                    Intrinsics.checkNotNull(hpuKe10);
                    String str9 = String.format(string9, Arrays.copyOf(new Object[]{hpuKe10.getLaneName()}, 1));
                    Intrinsics.checkNotNullExpressionValue(str9, "format(...)");
                    String string10 = getString(KOcix7AQ.wallet_passbook_toll_txn_id);
                    Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
                    HpuKe hpuKe11 = this.mPassagehistoryEntryfromPassbook;
                    Intrinsics.checkNotNull(hpuKe11);
                    String str10 = String.format(string10, Arrays.copyOf(new Object[]{hpuKe11.getTxnId()}, 1));
                    Intrinsics.checkNotNullExpressionValue(str10, "format(...)");
                    String strTrimIndent2 = StringsKt.trimIndent("\n                    " + str9 + "\n                    " + str10 + "\n                    ");
                    TextView textView13 = this.mLane;
                    if (textView13 != null) {
                        textView13.setText(strTrimIndent2);
                    }
                    TextView textView14 = this.mDate;
                    if (textView14 != null) {
                        textView14.setText(strMK94T2);
                    }
                    HpuKe hpuKe12 = this.mPassagehistoryEntryfromPassbook;
                    Intrinsics.checkNotNull(hpuKe12);
                    String txnStatus2 = hpuKe12.getTxnStatus();
                    HpuKe hpuKe13 = this.mPassagehistoryEntryfromPassbook;
                    Intrinsics.checkNotNull(hpuKe13);
                    String txnTypeApp2 = hpuKe13.getTxnTypeApp();
                    HpuKe hpuKe14 = this.mPassagehistoryEntryfromPassbook;
                    Intrinsics.checkNotNull(hpuKe14);
                    vo5p9AUA(txnStatus2, txnTypeApp2, hpuKe14.getNarration());
                }
            }
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), VxC6IxVA.wallet_pass_car);
            Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource, "decodeResource(...)");
            ImageView imageView = this.logo;
            Intrinsics.checkNotNull(imageView);
            imageView.setImageBitmap(MOQYNQe.eszJ2B0a.eszJ2B0a(bitmapDecodeResource, 5));
        } catch (Exception e10) {
            HicDZW.zDWsfFRp(e10);
        }
    }
}
