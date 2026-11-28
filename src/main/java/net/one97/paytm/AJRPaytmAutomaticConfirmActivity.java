package net.one97.paytm;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashMap;
import net.one97.paytm.common.entity.CJRPGTokenList;
import net.one97.paytm.common.entity.recharge.CJRRechargePayment;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.common.entity.shopping.CJRSavedCard;
import net.one97.paytm.common.entity.shopping.CJRSavedCards;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.homepage.fragment.CP.aOrlEQzSQza;
import net.one97.paytm.widget.PaytmAutomaticSavedCardsListview;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Deprecated
public class AJRPaytmAutomaticConfirmActivity extends CJRActionBarBaseActivity {
    public LinearLayout e6J7pX;
    public JSONObject fUgw8K;
    public String fhDfH;
    public Dialog fuOP47Cb;
    public ArrayList gCEutX;
    public boolean iSYsk6K;
    public LinearLayout j22Ow9vN;
    public String lMYBjm1Z;
    public CJRSavedCard n9X1Hwmn;
    public ProgressBar p6iT88D;
    public TextView pJRO5;
    public String pLwVUFgf;
    public int rpQQ1bZ;
    public TextView t6vEnjR;
    public TextView v89owQ;
    public CJROrderedCart vuQglJb;
    public String w8CBmK;
    public RelativeLayout wF4dOnYr;
    public String x7Pg0Y;
    public String xKNXp;
    public Nb.LNd998w yTL1Gt;
    public CJRSavedCards cYUiV = new CJRSavedCards();
    public final String mMP995 = "AJRPaytmAutomaticConfirmActivity";
    public String v5dmPkk = "<br/><br/> ";

    /* JADX INFO: compiled from: Obfuscated */
    public class GU39Hcg implements DialogInterface.OnClickListener {
        public GU39Hcg() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.dismiss();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements AdapterView.OnItemClickListener {
        public final /* synthetic */ Nb.N1vNRFSd njNibPNp;

        public LNd998w(Nb.N1vNRFSd n1vNRFSd) {
            this.njNibPNp = n1vNRFSd;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
            Nb.N1vNRFSd n1vNRFSd = this.njNibPNp;
            if (n1vNRFSd != null && n1vNRFSd.getCount() > 0) {
                this.njNibPNp.eszJ2B0a((String) this.njNibPNp.getItem(i10));
            }
            if (AJRPaytmAutomaticConfirmActivity.this.fuOP47Cb.isShowing()) {
                AJRPaytmAutomaticConfirmActivity.this.rpQQ1bZ = i10;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements AdapterView.OnItemClickListener {
        public MY3jR() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
            if (AJRPaytmAutomaticConfirmActivity.this.yTL1Gt == null || AJRPaytmAutomaticConfirmActivity.this.yTL1Gt.getCount() <= 0) {
                return;
            }
            AJRPaytmAutomaticConfirmActivity.this.yTL1Gt.aXYSYCVY((CJRSavedCard) AJRPaytmAutomaticConfirmActivity.this.yTL1Gt.getItem(i10));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements DialogInterface.OnClickListener {
        public N1vNRFSd() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            AJRPaytmAutomaticConfirmActivity aJRPaytmAutomaticConfirmActivity = AJRPaytmAutomaticConfirmActivity.this;
            aJRPaytmAutomaticConfirmActivity.ymaVJO((String) aJRPaytmAutomaticConfirmActivity.gCEutX.get(AJRPaytmAutomaticConfirmActivity.this.rpQQ1bZ));
            AJRPaytmAutomaticConfirmActivity.this.fuOP47Cb.dismiss();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements View.OnClickListener {
        public RFQ3AA8() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                String[] stringArray = AJRPaytmAutomaticConfirmActivity.this.getResources().getStringArray(R.array.automatic_recharge_duration);
                AJRPaytmAutomaticConfirmActivity.this.gCEutX = new ArrayList(Arrays.asList(stringArray));
                AJRPaytmAutomaticConfirmActivity.this.qg4zObi();
            } catch (Exception e10) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 implements DialogInterface.OnClickListener {
        public W7Cnq5() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            AJRPaytmAutomaticConfirmActivity.this.fl0uGCpi();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b implements DialogInterface.OnClickListener {
        public XbU7b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            AJRPaytmAutomaticConfirmActivity.this.fuOP47Cb.dismiss();
        }
    }

    private void initializeViews() {
        int iMyMyVU = p497q7.LNd998w.myMyVU(this);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.automatic_recharge_lyt);
        this.j22Ow9vN = linearLayout;
        linearLayout.setPadding(iMyMyVU, iMyMyVU, iMyMyVU, 0);
        this.e6J7pX = (LinearLayout) findViewById(R.id.saved_cards_lyt);
        this.p6iT88D = (ProgressBar) findViewById(R.id.saved_card_progress_bar);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.content_thumbnail_layout_automatic);
        relativeLayout.setVisibility(0);
        ((RelativeLayout) findViewById(R.id.automatic_change_lyt)).setVisibility(0);
        ImageView imageView = (ImageView) findViewById(R.id.content_thumbnail_automatic);
        ProgressBar progressBar = (ProgressBar) findViewById(R.id.automatic_img_loading);
        TextView textView = (TextView) findViewById(R.id.automatic_recharge_description);
        this.t6vEnjR = textView;
        if (this.fhDfH != null) {
            textView.setText(this.fhDfH + " " + getResources().getString(R.string.auto_rescharge_desc1) + " " + this.lMYBjm1Z + " " + getResources().getString(R.string.auto_rescharge_desc2) + " " + this.pLwVUFgf);
        }
        TextView textView2 = (TextView) findViewById(R.id.next_due_recharge);
        this.v89owQ = textView2;
        textView2.setPadding(0, iMyMyVU, 0, iMyMyVU);
        this.pJRO5 = (TextView) findViewById(R.id.automatic_recharge_money_desc);
        CJROrderedCart cJROrderedCart = this.vuQglJb;
        if (cJROrderedCart == null || cJROrderedCart.getProductDetail() == null || this.vuQglJb.getProductDetail().getVertical() == null) {
            this.pJRO5.setVisibility(8);
        } else if (this.vuQglJb.getProductDetail().getVertical().equalsIgnoreCase("Recharge")) {
            if (this.xKNXp != null) {
                this.v89owQ.setText(Html.fromHtml(getResources().getString(R.string.auto_recharge_due_date_desc1) + "<b>" + this.xKNXp + "</b>"));
            } else {
                this.v89owQ.setVisibility(8);
            }
            this.pJRO5.setText(Html.fromHtml(getResources().getString(R.string.automatic_recharge_money_desc_part_1) + this.v5dmPkk + getResources().getString(R.string.automatic_recharge_money_desc_part_3)));
        } else if (this.vuQglJb.getProductDetail().getVertical().equalsIgnoreCase(getResources().getString(R.string.fs_name_wallet))) {
            if (this.xKNXp != null) {
                this.v89owQ.setText(Html.fromHtml(getResources().getString(R.string.auto_recharge_due_date_desc2) + "<b>" + this.xKNXp + "</b>"));
            } else {
                this.v89owQ.setVisibility(8);
            }
            if (this.pLwVUFgf != null) {
                this.pJRO5.setText(Html.fromHtml(getResources().getString(R.string.automatic_wallet_money_desc_part_1) + this.v5dmPkk + getResources().getString(R.string.automatic_wallet_money_desc_part_2) + " " + this.pLwVUFgf + " " + getResources().getString(R.string.automatic_wallet_money_desc_part_3)));
            } else {
                this.pJRO5.setText(Html.fromHtml(getResources().getString(R.string.automatic_wallet_money_desc_part_1)));
            }
        }
        this.pJRO5.setPadding(0, iMyMyVU, 0, iMyMyVU);
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        Paint paint = shapeDrawable.getPaint();
        paint.setColor(getResources().getColor(R.color.gray));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
        relativeLayout.setBackground(shapeDrawable);
        if (this.w8CBmK != null) {
            com.paytm.utility.imagelib.VVpVRy.zPJpxWz(this).aXYSYCVY().pIeOLUO0(this.w8CBmK.replace(" ", "%20")).gbFHS2(null, new AAnYcst(imageView, progressBar));
        }
        ((TextView) findViewById(R.id.change_automatic_btn)).setOnClickListener(new RFQ3AA8());
        RelativeLayout relativeLayout2 = (RelativeLayout) findViewById(R.id.lyt_save_btn);
        this.wF4dOnYr = relativeLayout2;
        relativeLayout2.setPadding(0, iMyMyVU * 3, 0, 0);
    }

    public final String aYNvW() {
        try {
            return Uri.parse(GTMLoader.pGHyP().mdZSo()).buildUpon().appendQueryParameter("JsonData", "{\"SSOToken\":\"" + net.one97.paytm.utils.O0DWnU.oZ7qYn(this) + "\"}").build().toString();
        } catch (Exception e10) {
            if (!p497q7.Lx1jI.jAM6dcNA) {
                return null;
            }
            e10.getMessage();
            return null;
        }
    }

    public final void bHQIPFRl(CJRSavedCards cJRSavedCards) {
        try {
            this.p6iT88D.setVisibility(8);
            this.e6J7pX.setVisibility(0);
            this.wF4dOnYr.setVisibility(8);
            if (cJRSavedCards != null) {
                if (cJRSavedCards.getSavedCardList().size() <= 0) {
                    this.wF4dOnYr.setVisibility(8);
                    return;
                }
                ArrayList<CJRSavedCard> savedCardList = cJRSavedCards.getSavedCardList();
                ArrayList arrayList = new ArrayList();
                for (CJRSavedCard cJRSavedCard : savedCardList) {
                    if (cJRSavedCard.getPaymentmode().trim().equalsIgnoreCase("CC")) {
                        arrayList.add(cJRSavedCard);
                    }
                }
                if (arrayList.size() <= 0) {
                    this.wF4dOnYr.setVisibility(8);
                    return;
                }
                this.wF4dOnYr.setVisibility(0);
                b1ifR025(getResources().getString(R.string.save));
                PaytmAutomaticSavedCardsListview paytmAutomaticSavedCardsListview = (PaytmAutomaticSavedCardsListview) findViewById(R.id.saved_card_list);
                this.yTL1Gt = new Nb.LNd998w(this, arrayList, (CJRSavedCard) arrayList.get(0));
                paytmAutomaticSavedCardsListview.setChoiceMode(1);
                paytmAutomaticSavedCardsListview.setAdapter((ListAdapter) this.yTL1Gt);
                paytmAutomaticSavedCardsListview.setOnItemClickListener(new MY3jR());
            }
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public final void cVesuPTl(String str, JSONObject jSONObject, String str2) {
        String str3;
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        HashMap mapAXYSYCVY = p497q7.LNd998w.aXYSYCVY(map, this);
        String string = jSONObject != null ? jSONObject.toString() : null;
        String strBzHsCEa = p497q7.Lx1jI.bzHsCEa();
        if (Uri.parse(str).getQuery() != null) {
            str3 = str + "&wallet_token=" + str2 + "&client_id=" + strBzHsCEa;
        } else {
            str3 = str + "?wallet_token=" + str2 + "&client_id=" + strBzHsCEa;
        }
        CJRCommonNetworkCall cJRCommonNetworkCallAXYSYCVY = p601tl.LNd998w.aXYSYCVY(this, str3, this, mapAXYSYCVY, null, CJRCommonNetworkCall.MethodType.POST, string, new CJRRechargePayment(), CJRCommonNetworkCall.VerticalId.HOME, CJRCommonNetworkCall.UserFacing.SILENT);
        if (p497q7.LNd998w.dhljW(this)) {
            cJRCommonNetworkCallAXYSYCVY.performNetworkRequest();
        } else {
            jMJwZ(cJRCommonNetworkCallAXYSYCVY);
        }
    }

    public final void fl0uGCpi() {
        showProgressDialog(this, getResources().getString(R.string.please_wait_progress_msg));
        this.fUgw8K = idA9qq(false);
        oXeC8();
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, com.paytm.network.listener.PaytmCommonApiListener
    public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
        if (isFinishing()) {
            return;
        }
        removeProgressDialog();
        this.j22Ow9vN.setVisibility(0);
        this.p6iT88D.setVisibility(8);
        this.e6J7pX.setVisibility(0);
        if (networkCustomError != null) {
            if (!TextUtils.isEmpty(networkCustomError.getMessage()) && (networkCustomError.getMessage().equalsIgnoreCase("410") || networkCustomError.getMessage().equalsIgnoreCase("401"))) {
                net.one97.paytm.utils.PGzD6265.jAM6dcNA(this, networkCustomError, null, null, false);
                return;
            }
            if (networkCustomError.getMessage() == null || net.one97.paytm.utils.UvR31Td.ivfTYNl(this, networkCustomError)) {
                return;
            }
            if (networkCustomError.getMessage() != null && networkCustomError.getMessage().equalsIgnoreCase("parsing_error")) {
                p497q7.Lx1jI.dalcauvV(this, networkCustomError.getUrl(), String.valueOf(networkCustomError.getStatusCode()));
                return;
            }
            p497q7.Lx1jI.iu8f9oI(this, getResources().getString(R.string.network_error_heading), getResources().getString(R.string.network_error_message) + " " + networkCustomError.getUrl());
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x008b A[Catch: Exception -> 0x0085, TryCatch #1 {Exception -> 0x0085, blocks: (B:19:0x006e, B:22:0x0087, B:24:0x008b, B:25:0x009d, B:27:0x00a7), top: B:43:0x006e }] */
    /* JADX WARN: Code duplicated, block: B:27:0x00a7 A[Catch: Exception -> 0x0085, TRY_LEAVE, TryCatch #1 {Exception -> 0x0085, blocks: (B:19:0x006e, B:22:0x0087, B:24:0x008b, B:25:0x009d, B:27:0x00a7), top: B:43:0x006e }] */
    public final JSONObject idA9qq(boolean z10) {
        String str;
        JSONObject jSONObject = new JSONObject();
        CJROrderedCart cJROrderedCart = this.vuQglJb;
        try {
            CJROrderSummaryProductDetail productDetail = cJROrderedCart.getProductDetail();
            if (productDetail != null && !TextUtils.isEmpty(String.valueOf(productDetail.getId()))) {
                jSONObject.put("product_id", productDetail.getId());
            }
            jSONObject.put("qty", cJROrderedCart.getQuantity());
            if (cJROrderedCart.getRechargeConfiguration() != null) {
                JSONObject jSONObject2 = new JSONObject();
                if (cJROrderedCart.getRechargeNumber() != null) {
                    jSONObject2.put("recharge_number", cJROrderedCart.getRechargeNumber());
                }
                if (cJROrderedCart.getRechargePrice() != null) {
                    jSONObject2.put("price", Long.parseLong(cJROrderedCart.getRechargePrice()));
                }
                jSONObject.put("configuration", jSONObject2);
            }
        } catch (Exception unused) {
        }
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(jSONObject);
        JSONObject jSONObject3 = new JSONObject();
        if (z10) {
            try {
                jSONObject3.put("type", p497q7.SFMiYa.AUTOMATIC_TYPE_S2S);
                jSONObject3.put(p497q7.SFMiYa.AUTOMATIC_SAVED_CARD_ID, Long.parseLong(this.n9X1Hwmn.getCardID()));
                str = this.pLwVUFgf;
                if (str != null) {
                    jSONObject3.put(p497q7.SFMiYa.AUTOMATIC_INTERVAL, Integer.parseInt(str.split("\\s")[0]));
                }
                if (!TextUtils.isEmpty(cJROrderedCart.getRechargePrice())) {
                    jSONObject3.put("amount", Long.parseLong(cJROrderedCart.getRechargePrice()));
                }
            } catch (Exception e10) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            }
        } else {
            str = this.pLwVUFgf;
            if (str != null) {
                jSONObject3.put(p497q7.SFMiYa.AUTOMATIC_INTERVAL, Integer.parseInt(str.split("\\s")[0]));
            }
            if (!TextUtils.isEmpty(cJROrderedCart.getRechargePrice())) {
                jSONObject3.put("amount", Long.parseLong(cJROrderedCart.getRechargePrice()));
            }
        }
        JSONObject jSONObject4 = new JSONObject();
        try {
            jSONObject4.put("cart_items", jSONArray);
            jSONObject4.put(p497q7.SFMiYa.AUTOMATIC_SUBSCRIBE, true);
            jSONObject4.put(p497q7.SFMiYa.AUTOMATIC_SUBSCRIPTION_INFO, jSONObject3);
        } catch (Exception e11) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e11.getMessage();
            }
        }
        return jSONObject4;
    }

    public final void jm5yZfKh(CJRSavedCard cJRSavedCard) {
        try {
            showProgressDialog(this, getResources().getString(R.string.please_wait_progress_msg));
            this.fUgw8K = idA9qq(true);
            oXeC8();
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public final void jpIDt(CJRPGTokenList cJRPGTokenList) {
        if (cJRPGTokenList != null) {
            try {
                String strOsx7Pl0E = net.one97.paytm.utils.O0DWnU.osx7Pl0E(cJRPGTokenList);
                if (TextUtils.isEmpty(strOsx7Pl0E)) {
                    v8p4FNN(null);
                } else {
                    cVesuPTl(p497q7.Lx1jI.ivfTYNl(this, GTMLoader.pGHyP().q1ORKN()), this.fUgw8K, strOsx7Pl0E);
                }
            } catch (Exception e10) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            }
        }
    }

    public final void mOqPmzTu() {
        try {
            try {
                if (p497q7.LNd998w.dhljW(this)) {
                    p601tl.LNd998w.aXYSYCVY(this, aYNvW(), this, null, new HashMap(), CJRCommonNetworkCall.MethodType.POST, null, new CJRSavedCards(), CJRCommonNetworkCall.VerticalId.HOME, CJRCommonNetworkCall.UserFacing.SILENT).performNetworkRequest();
                    return;
                } else {
                    removeProgressDialog();
                    p497q7.Lx1jI.iu8f9oI(this, getResources().getString(R.string.title_connection_problem), getResources().getString(R.string.msg_connection_problem));
                    this.p6iT88D.setVisibility(8);
                    this.e6J7pX.setVisibility(0);
                    return;
                }
            } catch (Exception e10) {
                e = e10;
            }
        } catch (Exception e11) {
            e = e11;
        }
        if (p497q7.Lx1jI.jAM6dcNA) {
            e.getMessage();
        }
    }

    public final void oXeC8() {
        if (!TextUtils.isEmpty(net.one97.paytm.utils.CPitRVD.eszJ2B0a(getApplicationContext()).bsO5Vo("sso_token=", "", false))) {
            net.one97.paytm.utils.O0DWnU.zPJpxWz(this, this, CJRCommonNetworkCall.VerticalId.OAUTH);
        } else {
            removeProgressDialog();
            v8p4FNN(null);
        }
    }

    public void onAddCardClicked(View view) {
        try {
            rezJjFJo();
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, com.paytm.network.listener.PaytmCommonApiListener
    public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
        super.onApiSuccess(iJRPaytmDataModel);
        if (iJRPaytmDataModel instanceof CJRSavedCards) {
            CJRSavedCards cJRSavedCards = (CJRSavedCards) iJRPaytmDataModel;
            this.cYUiV = cJRSavedCards;
            bHQIPFRl(cJRSavedCards);
            return;
        }
        if (iJRPaytmDataModel instanceof CJRPGTokenList) {
            jpIDt((CJRPGTokenList) iJRPaytmDataModel);
            return;
        }
        if (iJRPaytmDataModel instanceof CJRRechargePayment) {
            CJRRechargePayment cJRRechargePayment = (CJRRechargePayment) iJRPaytmDataModel;
            try {
                if (cJRRechargePayment.getStatus() == null || !cJRRechargePayment.getStatus().equalsIgnoreCase("SUCCESS")) {
                    removeProgressDialog();
                    if (cJRRechargePayment.getCode() != 401) {
                        if (cJRRechargePayment.getError() != null) {
                            p497q7.Lx1jI.iu8f9oI(this, cJRRechargePayment.getError().getTitle(), cJRRechargePayment.getError().getMessage());
                            return;
                        }
                        return;
                    }
                    NetworkCustomError networkCustomError = new NetworkCustomError();
                    if (!TextUtils.isEmpty(GTMLoader.pGHyP().q1ORKN())) {
                        networkCustomError.setUrl(GTMLoader.pGHyP().q1ORKN());
                        if (cJRRechargePayment.getError() != null && !TextUtils.isEmpty(cJRRechargePayment.getError().getMessage())) {
                            networkCustomError.setAlertMessage(cJRRechargePayment.getError().getMessage());
                        }
                    }
                    v8p4FNN(networkCustomError);
                    return;
                }
                if (this.iSYsk6K) {
                    this.iSYsk6K = false;
                    Intent intent = new Intent(this, (Class<?>) AJROrderSummaryActivity.class);
                    intent.putExtra("From", p497q7.SFMiYa.PAYTM_AUTOMATIC);
                    if (cJRRechargePayment.getOrderId() != null) {
                        intent.putExtra("order_id", cJRRechargePayment.getOrderId());
                    }
                    startActivity(intent);
                } else {
                    Intent intent2 = new Intent(this, (Class<?>) AJRRechargePaymentActivity.class);
                    intent2.putExtra("Recharge_Payment_info", cJRRechargePayment);
                    intent2.putExtra("From", p497q7.SFMiYa.AUTO_RECHARGE);
                    removeProgressDialog();
                    startActivity(intent2);
                }
                removeProgressDialog();
                finish();
            } catch (Exception e10) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            }
        }
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.content_frame);
        this.dNE3s = frameLayout;
        frameLayout.addView(getLayoutInflater().inflate(R.layout.paytm_automatic_confirm_page, (ViewGroup) null));
        utI2b6(false);
        qfNLGfG(true);
        setTitle(getResources().getString(R.string.paytm_automatic));
        pWVfDNv();
        initializeViews();
        mOqPmzTu();
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        setEditViewVisibility(false);
        setSearchButtonVisibility(false);
        setNotificationViewVisibility(false);
        jLPNJQ(false);
        return super.onPrepareOptionsMenu(menu);
    }

    public void onSaveClick(View view) {
        super.onSignInMenuClick(view);
        Nb.LNd998w lNd998w = this.yTL1Gt;
        if (lNd998w != null) {
            this.n9X1Hwmn = lNd998w.eszJ2B0a();
        }
        CJRSavedCard cJRSavedCard = this.n9X1Hwmn;
        if (cJRSavedCard != null) {
            this.iSYsk6K = true;
            jm5yZfKh(cJRSavedCard);
        }
    }

    public void qg4zObi() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        TextView textView = new TextView(this);
        int iMyMyVU = p497q7.LNd998w.myMyVU(this);
        textView.setText(getResources().getString(R.string.auto_recharge_duration_label_recharge));
        textView.setPadding(iMyMyVU, iMyMyVU, iMyMyVU, iMyMyVU);
        textView.setGravity(17);
        textView.setTextSize(20.0f);
        textView.setTextColor(getResources().getColor(R.color.color_33b5e5));
        ListView listView = new ListView(this);
        listView.setChoiceMode(1);
        Nb.N1vNRFSd n1vNRFSd = new Nb.N1vNRFSd(this, this.pLwVUFgf, this.gCEutX, iMyMyVU);
        listView.setAdapter((ListAdapter) n1vNRFSd);
        listView.setOnItemClickListener(new LNd998w(n1vNRFSd));
        builder.setCustomTitle(textView);
        builder.setCancelable(false);
        builder.setInverseBackgroundForced(true);
        builder.setPositiveButton(getResources().getString(R.string.f3883ok), new N1vNRFSd());
        builder.setNegativeButton(getResources().getString(R.string.cancel), new XbU7b());
        builder.setView(listView);
        AlertDialog alertDialogCreate = builder.create();
        this.fuOP47Cb = alertDialogCreate;
        this.rpQQ1bZ = 0;
        alertDialogCreate.show();
    }

    public final void rezJjFJo() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getResources().getString(R.string.add_card_alert_title));
        builder.setMessage(getResources().getString(R.string.add_card_alert_desc)).setCancelable(false);
        builder.setPositiveButton(getResources().getString(R.string.continue_label), new W7Cnq5());
        builder.setNegativeButton(getResources().getString(R.string.cancel), new GU39Hcg());
        builder.show();
    }

    public final void ymaVJO(String str) {
        if (str != null) {
            try {
                this.pLwVUFgf = str;
                if (this.fhDfH != null) {
                    this.t6vEnjR.setText(this.fhDfH + " " + getResources().getString(R.string.auto_rescharge_desc1) + " " + this.lMYBjm1Z + " " + getResources().getString(R.string.auto_rescharge_desc2) + " " + str);
                }
                CJROrderedCart cJROrderedCart = this.vuQglJb;
                if (cJROrderedCart == null || cJROrderedCart.getProductDetail() == null || this.vuQglJb.getProductDetail().getVertical() == null) {
                    return;
                }
                if (this.vuQglJb.getProductDetail().getVertical().equalsIgnoreCase("Recharge")) {
                    this.v89owQ.setText(Html.fromHtml(getResources().getString(R.string.auto_recharge_due_date_desc1) + "<b>" + z8FYmQ(str) + "</b>"));
                    this.pJRO5.setText(Html.fromHtml(getResources().getString(R.string.automatic_recharge_money_desc_part_1) + this.v5dmPkk + getResources().getString(R.string.automatic_recharge_money_desc_part_3)));
                    return;
                }
                if (this.vuQglJb.getProductDetail().getVertical().equalsIgnoreCase(getResources().getString(R.string.fs_name_wallet))) {
                    this.v89owQ.setText(Html.fromHtml(getResources().getString(R.string.auto_recharge_due_date_desc2) + "<b>" + z8FYmQ(str) + "</b>"));
                    if (this.pLwVUFgf == null) {
                        this.pJRO5.setText(Html.fromHtml(getResources().getString(R.string.automatic_wallet_money_desc_part_1)));
                        return;
                    }
                    this.pJRO5.setText(Html.fromHtml(getResources().getString(R.string.automatic_wallet_money_desc_part_1) + this.v5dmPkk + getResources().getString(R.string.automatic_wallet_money_desc_part_2) + " " + this.pLwVUFgf + " " + getResources().getString(R.string.automatic_wallet_money_desc_part_3)));
                }
            } catch (Exception e10) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            }
        }
    }

    public final String z8FYmQ(String str) {
        try {
            Calendar calendar = Calendar.getInstance();
            calendar.add(5, Integer.parseInt(str.split("\\s")[0]));
            return new SimpleDateFormat("dd MMM yyyy").format(calendar.getTime());
        } catch (Exception e10) {
            if (!p497q7.Lx1jI.jAM6dcNA) {
                return "";
            }
            e10.getMessage();
            return "";
        }
    }

    private void pWVfDNv() {
        Intent intent = getIntent();
        if (intent != null) {
            this.pLwVUFgf = intent.getStringExtra("duration");
            this.x7Pg0Y = intent.getStringExtra("recharge_number");
            this.lMYBjm1Z = intent.getStringExtra(aOrlEQzSQza.FWQIrH);
            this.xKNXp = intent.getStringExtra(p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE);
            this.w8CBmK = intent.getStringExtra(p497q7.SFMiYa.AUTOMATIC_RECHARGE_OPERATOR_URL);
            this.vuQglJb = (CJROrderedCart) intent.getSerializableExtra("cart");
            this.fhDfH = intent.getStringExtra(p497q7.SFMiYa.AUTOMATIC_NAME);
        }
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity
    public void tsE7SX() {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements B7.RFQ3AA8 {
        public final /* synthetic */ ProgressBar aXYSYCVY;
        public final /* synthetic */ ImageView eszJ2B0a;

        public AAnYcst(ImageView imageView, ProgressBar progressBar) {
            this.eszJ2B0a = imageView;
            this.aXYSYCVY = progressBar;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Bitmap bitmap, B7.LNd998w lNd998w) {
            if (bitmap != null) {
                this.eszJ2B0a.setImageBitmap(bitmap);
                this.aXYSYCVY.setVisibility(8);
            }
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
        }
    }
}
