package net.one97.paytm;

import android.content.Intent;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.RatingBar;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import net.one97.paytm.common.entity.SellerRating.CJROrderSummaryRatingModel;
import net.one97.paytm.common.entity.SellerRating.CJROrderSummarySellarRating;
import net.one97.paytm.common.entity.SellerRating.CJRSellarRatingPostResponse;
import net.one97.paytm.gtm.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class AJRSellarRating extends CJRActionBarBaseActivity implements RatingBar.OnRatingBarChangeListener, DrXCNOo9.RFQ3AA8 {
    public TextView cYUiV;
    public TextView fhDfH;
    public DrXCNOo9 fuOP47Cb;
    public Button gCEutX;
    public RatingBar lMYBjm1Z;
    public ScrollView pJRO5;
    public RatingBar pLwVUFgf;
    public EditText t6vEnjR;
    public TextView v89owQ;
    public TextView w8CBmK;
    public RatingBar x7Pg0Y;
    public TextView xKNXp;
    public TextView yTL1Gt;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AJRSellarRating.this.pnM8H();
        }
    }

    public static String gYrer6(HashMap map) {
        StringBuilder sb2 = new StringBuilder();
        try {
            boolean z10 = true;
            for (Map.Entry entry : map.entrySet()) {
                if (z10) {
                    z10 = false;
                } else {
                    sb2.append("&");
                }
                sb2.append(URLEncoder.encode((String) entry.getKey(), "UTF-8"));
                sb2.append(p497q7.SFMiYa.EQUAL_TO);
                sb2.append(URLEncoder.encode((String) entry.getValue(), "UTF-8"));
            }
        } catch (UnsupportedEncodingException e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
        return sb2.toString();
    }

    private void initializeViews() {
        int iMyMyVU = p497q7.LNd998w.myMyVU(this);
        int i10 = iMyMyVU * 2;
        int i11 = (int) (((double) iMyMyVU) * 1.5d);
        ScrollView scrollView = (ScrollView) findViewById(R.id.rate_the_sellar);
        this.pJRO5 = scrollView;
        scrollView.setPadding(i10, 0, i10, i10);
        TextView textView = (TextView) findViewById(R.id.product_description_rate_type);
        this.fhDfH = textView;
        textView.setPadding(0, 0, 0, i11);
        TextView textView2 = (TextView) findViewById(R.id.product_packaging_rate_type);
        this.xKNXp = textView2;
        textView2.setPadding(0, 0, 0, i11);
        TextView textView3 = (TextView) findViewById(R.id.product_delivery_rate_type);
        this.w8CBmK = textView3;
        textView3.setPadding(0, 0, 0, i11);
        RatingBar ratingBar = (RatingBar) findViewById(R.id.rate_product_description);
        this.pLwVUFgf = ratingBar;
        ratingBar.setPadding(0, 0, 0, iMyMyVU);
        sKXAQ1t(this.pLwVUFgf);
        this.pLwVUFgf.setOnRatingBarChangeListener(this);
        RatingBar ratingBar2 = (RatingBar) findViewById(R.id.rate_product_packaging);
        this.x7Pg0Y = ratingBar2;
        ratingBar2.setPadding(0, 0, 0, iMyMyVU);
        this.x7Pg0Y.setOnRatingBarChangeListener(this);
        sKXAQ1t(this.x7Pg0Y);
        RatingBar ratingBar3 = (RatingBar) findViewById(R.id.rate_product_delivery);
        this.lMYBjm1Z = ratingBar3;
        ratingBar3.setPadding(0, 0, 0, iMyMyVU);
        this.lMYBjm1Z.setOnRatingBarChangeListener(this);
        sKXAQ1t(this.lMYBjm1Z);
        TextView textView4 = (TextView) findViewById(R.id.product_description);
        this.v89owQ = textView4;
        int i12 = iMyMyVU / 2;
        textView4.setPadding(0, i11, 0, i12);
        TextView textView5 = (TextView) findViewById(R.id.product_packaging);
        this.yTL1Gt = textView5;
        textView5.setPadding(0, iMyMyVU, 0, i12);
        TextView textView6 = (TextView) findViewById(R.id.product_delivery);
        this.cYUiV = textView6;
        textView6.setPadding(0, iMyMyVU, 0, i12);
        Button button = (Button) findViewById(R.id.btn_submit_btn);
        this.gCEutX = button;
        button.setOnClickListener(new MY3jR());
        EditText editText = (EditText) findViewById(R.id.user_comments);
        this.t6vEnjR = editText;
        editText.setPadding(0, iMyMyVU, iMyMyVU, i10 + i10);
    }

    public final void cVesuPTl() {
        CJROrderSummaryRatingModel cJROrderSummaryRatingModel = new CJROrderSummaryRatingModel();
        Intent intent = getIntent();
        cJROrderSummaryRatingModel.setIsRated(false);
        if (intent != null && intent.hasExtra("item_id")) {
            cJROrderSummaryRatingModel.setItemId(intent.getLongExtra("item_id", 0L));
        }
        RatingBar ratingBar = this.pLwVUFgf;
        if (ratingBar != null) {
            cJROrderSummaryRatingModel.setProductDescRating(ratingBar.getRating());
        }
        RatingBar ratingBar2 = this.x7Pg0Y;
        if (ratingBar2 != null) {
            cJROrderSummaryRatingModel.setProductPackagingRating(ratingBar2.getRating());
        }
        RatingBar ratingBar3 = this.lMYBjm1Z;
        if (ratingBar3 != null) {
            cJROrderSummaryRatingModel.setProductDeliveryRating(ratingBar3.getRating());
        }
        ArrayList<CJROrderSummaryRatingModel> arrayList = new ArrayList<>();
        arrayList.add(cJROrderSummaryRatingModel);
        CJROrderSummarySellarRating cJROrderSummarySellarRating = new CJROrderSummarySellarRating();
        cJROrderSummarySellarRating.setSellarRatingModel(arrayList);
        if (intent != null && intent.hasExtra("item_id") && intent.hasExtra("merchant_id")) {
            this.fuOP47Cb.zDWsfFRp("item_id=" + intent.getLongExtra("item_id", 0L) + "_merchant_id=" + intent.getLongExtra("merchant_id", 0L), cJROrderSummarySellarRating);
        }
    }

    public final void fl0uGCpi() {
        try {
            int iCeil = (int) Math.ceil(this.x7Pg0Y.getRating());
            idA9qq();
            String strPShAnnp = pShAnnp(iCeil);
            if (strPShAnnp == null) {
                this.xKNXp.setVisibility(8);
            } else {
                this.xKNXp.setVisibility(0);
                this.xKNXp.setText(strPShAnnp);
            }
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, com.paytm.network.listener.PaytmCommonApiListener
    public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
        if (isFinishing()) {
            return;
        }
        removeProgressDialog();
        if (networkCustomError != null) {
            if (!TextUtils.isEmpty(networkCustomError.getMessage()) && (networkCustomError.getMessage().equalsIgnoreCase("410") || networkCustomError.getMessage().equalsIgnoreCase("401"))) {
                net.one97.paytm.utils.UvR31Td.uTIfLNK0(this, networkCustomError, "", null, false);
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

    public final void idA9qq() {
        int iCeil = (int) Math.ceil(this.x7Pg0Y.getRating());
        int iCeil2 = (int) Math.ceil(this.lMYBjm1Z.getRating());
        int iCeil3 = (int) Math.ceil(this.pLwVUFgf.getRating());
        if (iCeil2 == 0 || iCeil3 == 0 || iCeil == 0) {
            this.gCEutX.setEnabled(false);
        } else {
            this.gCEutX.setEnabled(true);
        }
    }

    public final void jbJcSKo() {
        try {
            int iCeil = (int) Math.ceil(this.lMYBjm1Z.getRating());
            idA9qq();
            String strPShAnnp = pShAnnp(iCeil);
            if (strPShAnnp == null) {
                this.w8CBmK.setVisibility(8);
            } else {
                this.w8CBmK.setVisibility(0);
                this.w8CBmK.setText(strPShAnnp);
            }
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public final void lCjgB6Qn() {
        try {
            int iCeil = (int) Math.ceil(this.pLwVUFgf.getRating());
            idA9qq();
            String strPShAnnp = pShAnnp(iCeil);
            if (strPShAnnp == null) {
                this.fhDfH.setVisibility(8);
            } else {
                this.fhDfH.setVisibility(0);
                this.fhDfH.setText(strPShAnnp);
            }
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public final void nQhc4EwB(CJRSellarRatingPostResponse cJRSellarRatingPostResponse) {
        if (cJRSellarRatingPostResponse == null || cJRSellarRatingPostResponse.getSuccessMessage() == null || !cJRSellarRatingPostResponse.getSuccessMessage().equalsIgnoreCase("Success")) {
            return;
        }
        cVesuPTl();
        View viewInflate = getLayoutInflater().inflate(R.layout.sellar_rating_custom_toast, (ViewGroup) findViewById(R.id.sellar_rating_custom_toast_lyt));
        Toast toast = new Toast(getApplicationContext());
        toast.setDuration(0);
        toast.setGravity(17, 0, 0);
        toast.setView(viewInflate);
        toast.show();
        finish();
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, com.paytm.network.listener.PaytmCommonApiListener
    public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
        super.onApiSuccess(iJRPaytmDataModel);
        if (iJRPaytmDataModel instanceof CJRSellarRatingPostResponse) {
            removeProgressDialog();
            nQhc4EwB((CJRSellarRatingPostResponse) iJRPaytmDataModel);
        }
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.content_frame);
        this.dNE3s = frameLayout;
        frameLayout.addView(getLayoutInflater().inflate(R.layout.activity_rate_sellar, (ViewGroup) null));
        utI2b6(false);
        qfNLGfG(true);
        setTitle(getResources().getString(R.string.rate_the_sellar));
        initializeViews();
        DrXCNOo9 drXCNOo9 = new DrXCNOo9(this);
        this.fuOP47Cb = drXCNOo9;
        drXCNOo9.ivfTYNl(this);
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        setEditViewVisibility(false);
        setSearchButtonVisibility(false);
        setNotificationViewVisibility(false);
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // android.widget.RatingBar.OnRatingBarChangeListener
    public void onRatingChanged(RatingBar ratingBar, float f10, boolean z10) {
        switch (ratingBar.getId()) {
            case R.id.rate_product_delivery /* 2131368870 */:
                jbJcSKo();
                break;
            case R.id.rate_product_description /* 2131368871 */:
                lCjgB6Qn();
                break;
            case R.id.rate_product_packaging /* 2131368872 */:
                fl0uGCpi();
                break;
        }
    }

    public final String pShAnnp(int i10) {
        if (i10 == 1) {
            return getResources().getString(R.string.one_rating);
        }
        if (i10 == 2) {
            return getResources().getString(R.string.two_rating);
        }
        if (i10 == 3) {
            return getResources().getString(R.string.three_rating);
        }
        if (i10 == 4) {
            return getResources().getString(R.string.four_rating);
        }
        if (i10 != 5) {
            return null;
        }
        return getResources().getString(R.string.five_rating);
    }

    public final void pnM8H() {
        try {
            String strK85yoboL = GTMLoader.pGHyP().k85yoboL();
            if (!URLUtil.isValidUrl(strK85yoboL)) {
                return;
            }
            String strIvfTYNl = p497q7.Lx1jI.ivfTYNl(this, strK85yoboL);
            HashMap map = new HashMap();
            map.put("Content-Type", "application/x-www-form-urlencoded");
            HashMap map2 = new HashMap();
            try {
                Intent intent = getIntent();
                map2.put("source", "order_summary");
                map2.put("channel", "androidapp");
                if (intent != null && intent.hasExtra("item_id")) {
                    map2.put("item_id", String.valueOf(intent.getLongExtra("item_id", 0L)));
                }
                if (intent != null && intent.hasExtra("merchant_id")) {
                    map2.put("merchant_id", String.valueOf(intent.getLongExtra("merchant_id", 0L)));
                }
                EditText editText = this.t6vEnjR;
                if (editText != null && !TextUtils.isEmpty(editText.getText().toString())) {
                    map2.put(p497q7.SFMiYa.SELLAR_RATING_REVIEW, this.t6vEnjR.getText().toString());
                }
                RatingBar ratingBar = this.pLwVUFgf;
                if (ratingBar != null) {
                    map2.put(p497q7.SFMiYa.SELLAR_S1, String.valueOf(ratingBar.getRating()));
                }
                RatingBar ratingBar2 = this.x7Pg0Y;
                if (ratingBar2 != null) {
                    map2.put(p497q7.SFMiYa.SELLAR_S2, String.valueOf(ratingBar2.getRating()));
                }
                RatingBar ratingBar3 = this.lMYBjm1Z;
                if (ratingBar3 != null) {
                    map2.put(p497q7.SFMiYa.SELLAR_S3, String.valueOf(ratingBar3.getRating()));
                }
                map2.put("set_id", "1");
            } catch (Exception e10) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            }
            try {
                CJRCommonNetworkCall cJRCommonNetworkCallAXYSYCVY = p601tl.LNd998w.aXYSYCVY(this, strIvfTYNl, this, map, null, CJRCommonNetworkCall.MethodType.POST, gYrer6(map2), new CJRSellarRatingPostResponse(), CJRCommonNetworkCall.VerticalId.HOME, CJRCommonNetworkCall.UserFacing.SILENT);
                if (p497q7.LNd998w.dhljW(this)) {
                    cJRCommonNetworkCallAXYSYCVY.performNetworkRequest();
                    showProgressDialog(this, getResources().getString(R.string.please_wait_progress_msg));
                } else {
                    jMJwZ(cJRCommonNetworkCallAXYSYCVY);
                    removeProgressDialog();
                }
                return;
            } catch (Exception e11) {
                e = e11;
            }
        } catch (Exception e12) {
            e = e12;
        }
        if (p497q7.Lx1jI.jAM6dcNA) {
            e.getMessage();
        }
    }

    public final void sKXAQ1t(RatingBar ratingBar) {
        ratingBar.setNumStars(5);
        LayerDrawable layerDrawable = (LayerDrawable) ratingBar.getProgressDrawable();
        Drawable drawable = layerDrawable.getDrawable(2);
        int color = getResources().getColor(R.color.orange_promo_msg);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        drawable.setColorFilter(color, mode);
        layerDrawable.getDrawable(1).setColorFilter(getResources().getColor(R.color.gray), mode);
        layerDrawable.getDrawable(0).setColorFilter(getResources().getColor(R.color.gray), mode);
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity
    public void tsE7SX() {
    }

    @Override // net.one97.paytm.DrXCNOo9.RFQ3AA8
    public void pCNha(CJROrderSummarySellarRating cJROrderSummarySellarRating) {
    }
}
