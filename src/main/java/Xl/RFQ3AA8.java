package Xl;

import Yl.XbU7b;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.widget.NestedScrollView;
import androidx.viewpager.widget.ViewPager;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import net.one97.paytm.common.entity.recharge.CJRActiveMetroTicketModel;
import net.one97.paytm.common.entity.recharge.CJRActiveMetroTicketQRItemModel;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.paytm.recharge.SFMiYa;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.di.helper.GTMLoader;
import net.one97.paytm.recharge.metro.utils.CJRMetroUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class RFQ3AA8 extends androidx.viewpager.widget.MY3jR implements ViewPager.JQAVH, net.one97.paytm.recharge.metro.utils.AAnYcst.InterfaceC1958AAnYcst {
    public static final Integer sRtu3PUY = 180;
    public boolean bBHqyf;
    public Runnable cOkM2;
    public ViewGroup ca3iT;
    public XbU7b dNE3s;
    public View.OnClickListener fdmP9GD;
    public Context gmzPK;
    public boolean i2VlO;
    public final String njNibPNp;
    public List pz7TsV;
    public final String vo5p9AUA;
    public CJRActiveMetroTicketModel vskcqLTQ;
    public int xINpNt2d;
    public String xnFvJEz;
    public String zYD7SXW6;
    public boolean zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements View.OnClickListener {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ CJRActiveMetroTicketModel njNibPNp;
        public final /* synthetic */ CJRActiveMetroTicketQRItemModel vo5p9AUA;

        public AAnYcst(CJRActiveMetroTicketModel cJRActiveMetroTicketModel, CJRActiveMetroTicketQRItemModel cJRActiveMetroTicketQRItemModel, String str) {
            this.njNibPNp = cJRActiveMetroTicketModel;
            this.vo5p9AUA = cJRActiveMetroTicketQRItemModel;
            this.gmzPK = str;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (p025am.MY3jR.INSTANCE.validateIsAlreadyClicked(this)) {
                return;
            }
            View.OnClickListener onClickListener = RFQ3AA8.this.fdmP9GD;
            if (onClickListener instanceof InterfaceC0236RFQ3AA8) {
                ((InterfaceC0236RFQ3AA8) onClickListener).i8UtiT(view, this.njNibPNp, this.vo5p9AUA, this.gmzPK);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public final /* synthetic */ CJRActiveMetroTicketQRItemModel gmzPK;
        public final /* synthetic */ int njNibPNp;
        public final /* synthetic */ CJRActiveMetroTicketModel vo5p9AUA;

        public MY3jR(int i10, CJRActiveMetroTicketModel cJRActiveMetroTicketModel, CJRActiveMetroTicketQRItemModel cJRActiveMetroTicketQRItemModel) {
            this.njNibPNp = i10;
            this.vo5p9AUA = cJRActiveMetroTicketModel;
            this.gmzPK = cJRActiveMetroTicketQRItemModel;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (p025am.MY3jR.INSTANCE.validateIsAlreadyClicked(this)) {
                return;
            }
            RFQ3AA8 rfq3aa8 = RFQ3AA8.this;
            if (rfq3aa8.fdmP9GD instanceof InterfaceC0236RFQ3AA8) {
                rfq3aa8.yxejkub(this.njNibPNp, this.vo5p9AUA, this.gmzPK);
            }
            if (TextUtils.isEmpty(RFQ3AA8.this.zYD7SXW6)) {
                return;
            }
            if (RFQ3AA8.this.zYD7SXW6.equalsIgnoreCase("Metro QR Ticket")) {
                RFQ3AA8.this.uTIfLNK0("/mumbai-metro/qr", "mumbai_metro_qr", Ac.RFQ3AA8.GTM_KEY_MUMBAI_METRO_EVENT_ACTION_NEED_HELP_CLICKED);
            } else if (RFQ3AA8.this.zYD7SXW6.equalsIgnoreCase("Trip Pass")) {
                RFQ3AA8.this.uTIfLNK0("/mumbai-metro/tp", "mumbai_metro_tp", Ac.RFQ3AA8.GTM_KEY_MUMBAI_METRO_EVENT_ACTION_NEED_HELP_CLICKED);
            } else if (RFQ3AA8.this.zYD7SXW6.equalsIgnoreCase("Store Value Pass")) {
                RFQ3AA8.this.uTIfLNK0("/mumbai-metro/svp", "mumbai_metro_svp", Ac.RFQ3AA8.GTM_KEY_MUMBAI_METRO_EVENT_ACTION_NEED_HELP_CLICKED);
            }
        }
    }

    /* JADX INFO: renamed from: Xl.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC0236RFQ3AA8 {
        void i8UtiT(View view, CJRActiveMetroTicketModel cJRActiveMetroTicketModel, CJRActiveMetroTicketQRItemModel cJRActiveMetroTicketQRItemModel, String str);
    }

    public RFQ3AA8() {
        this.njNibPNp = Ac.RFQ3AA8.GTM_KEY_MUMBAI_METRO_EVENT_ACTION_NEED_HELP_CLICKED;
        this.vo5p9AUA = "EXPIRED";
        this.zigsCJW = false;
        this.ca3iT = null;
        this.bBHqyf = false;
    }

    public static /* synthetic */ Unit ivfTYNl(RFQ3AA8 rfq3aa8, String str, String str2, String str3) {
        rfq3aa8.getClass();
        HashMap map = new HashMap();
        map.put("event_category", str);
        map.put("event_action", str2);
        map.put("screenName", str3);
        map.put("vertical_name", Ac.RFQ3AA8.POSTPAID_PREPAID_VERTICLE_NAME);
        Ql.AAnYcst.eszJ2B0a.osx7Pl0E(map, rfq3aa8.gmzPK);
        return null;
    }

    public static long rjljd6i(String str) {
        Integer numValueOf;
        try {
            numValueOf = Integer.valueOf(Integer.parseInt(str));
        } catch (Exception unused) {
            numValueOf = null;
        }
        if (numValueOf == null || numValueOf.intValue() <= 0) {
            numValueOf = sRtu3PUY;
        }
        return ((long) (numValueOf.intValue() > 10 ? numValueOf.intValue() - 5 : numValueOf.intValue())) * 1000;
    }

    public static void zPJpxWz(ImageView imageView, String str) {
        if (imageView != null) {
            try {
                if (imageView.getContext() != null) {
                    Context context = imageView.getContext();
                    imageView.setImageBitmap(p035b1.MY3jR.eszJ2B0a(str, context, Ac.MY3jR.eszJ2B0a(CJRWalletConstants.BALANCE_INSUFFICIENT, context), Ac.MY3jR.eszJ2B0a(243, context), false));
                    return;
                }
            } catch (Exception e10) {
                e10.getMessage();
                return;
            }
        }
        throw new NullPointerException("Image View or Context cannot be null.");
    }

    @Override // net.one97.paytm.recharge.metro.utils.AAnYcst.InterfaceC1958AAnYcst
    public void aXYSYCVY(Context context, View view, int i10, boolean z10) {
        if (view != null) {
            if (!this.bBHqyf && (CJRMetroUtils.eszJ2B0a.eTQUrp() || !GTMLoader.eszJ2B0a.wzitIAJ8() || !z10)) {
                this.dNE3s.zECWbFJ(false);
            } else {
                this.dNE3s.zECWbFJ(true);
                this.i2VlO = z10;
            }
        }
    }

    @Override // androidx.viewpager.widget.MY3jR
    public void destroyItem(ViewGroup viewGroup, int i10, Object obj) {
        viewGroup.removeView((NestedScrollView) obj);
    }

    @Override // androidx.viewpager.widget.MY3jR
    public int getCount() {
        List list = this.pz7TsV;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.viewpager.widget.MY3jR
    public CharSequence getPageTitle(int i10) {
        return this.gmzPK.getString(Gyx10a.metro_passengers, Integer.valueOf(i10 + 1));
    }

    @Override // androidx.viewpager.widget.MY3jR
    public Object instantiateItem(ViewGroup viewGroup, int i10) {
        this.ca3iT = viewGroup;
        return q1ORKN(viewGroup, i10, this.vskcqLTQ, (CJRActiveMetroTicketQRItemModel) this.pz7TsV.get(i10));
    }

    @Override // androidx.viewpager.widget.MY3jR
    public boolean isViewFromObject(View view, Object obj) {
        return view == ((NestedScrollView) obj);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0341  */
    /* JADX WARN: Code duplicated, block: B:102:0x034b  */
    /* JADX WARN: Code duplicated, block: B:103:0x0351  */
    /* JADX WARN: Code duplicated, block: B:111:0x038a A[Catch: Exception -> 0x0388, TRY_LEAVE, TryCatch #0 {Exception -> 0x0388, blocks: (B:104:0x0362, B:106:0x0368, B:108:0x0374, B:111:0x038a), top: B:122:0x0362 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x039b  */
    /* JADX WARN: Code duplicated, block: B:119:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:55:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:60:0x020f  */
    /* JADX WARN: Code duplicated, block: B:63:0x0219  */
    /* JADX WARN: Code duplicated, block: B:66:0x0235  */
    /* JADX WARN: Code duplicated, block: B:68:0x0247  */
    /* JADX WARN: Code duplicated, block: B:96:0x031f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0339  */
    public Object q1ORKN(ViewGroup viewGroup, int i10, CJRActiveMetroTicketModel cJRActiveMetroTicketModel, CJRActiveMetroTicketQRItemModel cJRActiveMetroTicketQRItemModel) {
        CJRMetroUtils.RFQ3AA8 rfq3aa8;
        CJRMetroUtils.Companion companion;
        CJRMetroUtils.Companion companion2;
        int i11;
        int i12;
        String str;
        CJRMetroUtils.RFQ3AA8 rfq3aa9;
        String status;
        CJRMetroUtils.RFQ3AA8 rfq3aa10;
        CJRMetroUtils.RFQ3AA8 rfq3aa11;
        View viewInflate = LayoutInflater.from(this.gmzPK).inflate(SFMiYa.metro_qrcode_details_fragment, (ViewGroup) null, false);
        TextView textView = (TextView) viewInflate.findViewById(VVpVRy.tv_metro_station);
        ImageView imageView = (ImageView) viewInflate.findViewById(VVpVRy.e_qr_image);
        FrameLayout frameLayout = (FrameLayout) viewInflate.findViewById(VVpVRy.layout_expired);
        TextView textView2 = (TextView) frameLayout.findViewById(VVpVRy.tv_qr_expired);
        TextView textView3 = (TextView) viewInflate.findViewById(VVpVRy.tv_ticket_time);
        TextView textView4 = (TextView) viewInflate.findViewById(VVpVRy.tv_share_ticket);
        View viewFindViewById = viewInflate.findViewById(VVpVRy.view_before_share);
        View viewFindViewById2 = viewInflate.findViewById(VVpVRy.view_after_need_help);
        TextView textView5 = (TextView) viewInflate.findViewById(VVpVRy.txt_trip_left);
        TextView textView6 = (TextView) viewInflate.findViewById(VVpVRy.tv_need_help);
        TextView textView7 = (TextView) viewInflate.findViewById(VVpVRy.tv_view_ticket_details);
        String balanceAmount = cJRActiveMetroTicketModel.getBalanceAmount();
        if (TextUtils.isEmpty(balanceAmount)) {
            balanceAmount = CJRMetroUtils.eszJ2B0a.zDWsfFRp(cJRActiveMetroTicketModel);
        }
        String str2 = balanceAmount;
        CJRMetroUtils.Companion companion3 = CJRMetroUtils.eszJ2B0a;
        textView.setText(companion3.qLLw0g(this.gmzPK, TextUtils.isEmpty(cJRActiveMetroTicketModel.getSubType()) ? cJRActiveMetroTicketModel.getProductType() : cJRActiveMetroTicketModel.getSubType(), cJRActiveMetroTicketModel.getSource(), cJRActiveMetroTicketModel.getDestination(), str2, true));
        textView3.setText(cJRActiveMetroTicketQRItemModel.getExpiry());
        textView6.setText(this.gmzPK.getString(Gyx10a.metro_mumbai_help));
        if ((!TextUtils.isEmpty(this.xnFvJEz) && this.xnFvJEz.equalsIgnoreCase("Delhi Metro")) || "EXPIRED".equalsIgnoreCase(cJRActiveMetroTicketQRItemModel.getStatus())) {
            textView4.setVisibility(8);
            viewFindViewById.setVisibility(8);
        }
        CJRMetroUtils.RFQ3AA8 rfq3aa12 = CJRMetroUtils.RFQ3AA8.TRIP_PASS;
        try {
            if (!rfq3aa12.getValue().equalsIgnoreCase(cJRActiveMetroTicketModel.getProductType())) {
                CJRMetroUtils.RFQ3AA8 rfq3aa13 = CJRMetroUtils.RFQ3AA8.TP;
                rfq3aa8 = rfq3aa12;
                if (!rfq3aa13.getValue().equals(cJRActiveMetroTicketModel.getProductType()) && !rfq3aa8.getValue().equalsIgnoreCase(cJRActiveMetroTicketModel.getSubType())) {
                    CJRMetroUtils.MY3jR mY3jR = CJRMetroUtils.MY3jR.TRIPPASS;
                    if (!mY3jR.getValue().equalsIgnoreCase(cJRActiveMetroTicketModel.getSubType())) {
                        CJRMetroUtils.MY3jR mY3jR2 = CJRMetroUtils.MY3jR.TRIPPASS_10;
                        if (!mY3jR2.getValue().equalsIgnoreCase(cJRActiveMetroTicketModel.getSubType())) {
                            CJRMetroUtils.MY3jR mY3jR3 = CJRMetroUtils.MY3jR.TRIPPASS_30;
                            if (!mY3jR3.getValue().equalsIgnoreCase(cJRActiveMetroTicketModel.getSubType())) {
                                CJRMetroUtils.MY3jR mY3jR4 = CJRMetroUtils.MY3jR.TRIPPASS_45;
                                if (!mY3jR4.getValue().equalsIgnoreCase(cJRActiveMetroTicketModel.getSubType()) && !mY3jR.getValue().equalsIgnoreCase(cJRActiveMetroTicketModel.getProductType()) && !mY3jR2.getValue().equalsIgnoreCase(cJRActiveMetroTicketModel.getProductType()) && !mY3jR3.getValue().equalsIgnoreCase(cJRActiveMetroTicketModel.getProductType()) && !mY3jR4.getValue().equalsIgnoreCase(cJRActiveMetroTicketModel.getProductType()) && !rfq3aa13.getValue().equals(cJRActiveMetroTicketModel.getSubType())) {
                                    companion2 = companion3;
                                    i11 = 0;
                                }
                            }
                        }
                    }
                }
                if (!"PENALTY".equalsIgnoreCase(cJRActiveMetroTicketModel.getType()) || cJRActiveMetroTicketQRItemModel.isPenaltyTicket()) {
                    i12 = 8;
                    textView6.setVisibility(8);
                    viewFindViewById2.setVisibility(8);
                } else {
                    textView6.setVisibility(i11);
                    viewFindViewById2.setVisibility(i11);
                    i12 = 8;
                }
                if (TextUtils.isEmpty(str2)) {
                    str2 = "0";
                }
                str = str2;
                if (companion2.eTQUrp()) {
                    textView6.setVisibility(i12);
                    viewFindViewById2.setVisibility(i12);
                    textView4.setVisibility(i12);
                    viewFindViewById.setVisibility(i12);
                }
                rfq3aa9 = CJRMetroUtils.RFQ3AA8.SVP;
                if (rfq3aa9.getValue().equalsIgnoreCase(cJRActiveMetroTicketModel.getProductType())) {
                    textView4.setVisibility(8);
                    viewFindViewById.setVisibility(8);
                    textView7.setText(Gyx10a.metro_mumbai_view_pass_details);
                } else {
                    rfq3aa10 = CJRMetroUtils.RFQ3AA8.STORE_VALUE;
                    if (rfq3aa10.getValue().equalsIgnoreCase(cJRActiveMetroTicketModel.getProductType())) {
                        textView4.setVisibility(8);
                        viewFindViewById.setVisibility(8);
                        textView7.setText(Gyx10a.metro_mumbai_view_pass_details);
                    } else {
                        rfq3aa11 = CJRMetroUtils.RFQ3AA8.TP;
                        if (!rfq3aa11.getValue().equalsIgnoreCase(cJRActiveMetroTicketModel.getProductType()) || rfq3aa8.getValue().equalsIgnoreCase(cJRActiveMetroTicketModel.getProductType())) {
                            textView4.setVisibility(8);
                            viewFindViewById.setVisibility(8);
                            textView7.setText(Gyx10a.metro_mumbai_view_pass_details);
                        } else {
                            CJRMetroUtils.MY3jR mY3jR5 = CJRMetroUtils.MY3jR.TRIPPASS;
                            if (mY3jR5.getValue().equalsIgnoreCase(cJRActiveMetroTicketModel.getProductType())) {
                                textView4.setVisibility(8);
                                viewFindViewById.setVisibility(8);
                                textView7.setText(Gyx10a.metro_mumbai_view_pass_details);
                            } else {
                                CJRMetroUtils.MY3jR mY3jR6 = CJRMetroUtils.MY3jR.TRIPPASS_10;
                                if (mY3jR6.getValue().equalsIgnoreCase(cJRActiveMetroTicketModel.getProductType())) {
                                    textView4.setVisibility(8);
                                    viewFindViewById.setVisibility(8);
                                    textView7.setText(Gyx10a.metro_mumbai_view_pass_details);
                                } else {
                                    CJRMetroUtils.MY3jR mY3jR7 = CJRMetroUtils.MY3jR.TRIPPASS_30;
                                    if (mY3jR7.getValue().equalsIgnoreCase(cJRActiveMetroTicketModel.getProductType())) {
                                        textView4.setVisibility(8);
                                        viewFindViewById.setVisibility(8);
                                        textView7.setText(Gyx10a.metro_mumbai_view_pass_details);
                                    } else {
                                        CJRMetroUtils.MY3jR mY3jR8 = CJRMetroUtils.MY3jR.TRIPPASS_45;
                                        if (mY3jR8.getValue().equalsIgnoreCase(cJRActiveMetroTicketModel.getProductType()) || mY3jR5.getValue().equalsIgnoreCase(cJRActiveMetroTicketModel.getSubType()) || mY3jR6.getValue().equalsIgnoreCase(cJRActiveMetroTicketModel.getSubType()) || mY3jR7.getValue().equalsIgnoreCase(cJRActiveMetroTicketModel.getSubType()) || mY3jR8.getValue().equalsIgnoreCase(cJRActiveMetroTicketModel.getSubType()) || rfq3aa9.getValue().equalsIgnoreCase(cJRActiveMetroTicketModel.getSubType()) || rfq3aa10.getValue().equalsIgnoreCase(cJRActiveMetroTicketModel.getSubType()) || rfq3aa11.getValue().equalsIgnoreCase(cJRActiveMetroTicketModel.getSubType()) || rfq3aa8.getValue().equalsIgnoreCase(cJRActiveMetroTicketModel.getSubType())) {
                                            textView4.setVisibility(8);
                                            viewFindViewById.setVisibility(8);
                                            textView7.setText(Gyx10a.metro_mumbai_view_pass_details);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                status = cJRActiveMetroTicketQRItemModel.getStatus();
                status.getClass();
                if (!status.equals("EXPIRED")) {
                    frameLayout.setVisibility(0);
                    textView6.setVisibility(8);
                    viewFindViewById2.setVisibility(8);
                    textView2.setText(Gyx10a.metro_mumbai_btn_expired);
                } else if (status.equals("ACTIVE")) {
                    frameLayout.setVisibility(8);
                } else {
                    frameLayout.setVisibility(0);
                    textView2.setText(Gyx10a.metro_mumbai_btn_new_qr);
                }
                if (cJRActiveMetroTicketModel.getIsDynamicQR() == null && cJRActiveMetroTicketModel.getIsDynamicQR().equals("1")) {
                    uYRSwDm(imageView, cJRActiveMetroTicketQRItemModel.getQrCode(), Long.valueOf(rjljd6i(cJRActiveMetroTicketModel.getQrRefreshRateInSecs())));
                } else {
                    zPJpxWz(imageView, cJRActiveMetroTicketQRItemModel.getQrCode());
                }
                if (textView6.getVisibility() == 0) {
                    textView6.setOnClickListener(new MY3jR(i10, cJRActiveMetroTicketModel, cJRActiveMetroTicketQRItemModel));
                }
                if (textView7.getVisibility() == 0) {
                    textView7.setOnClickListener(new AAnYcst(cJRActiveMetroTicketModel, cJRActiveMetroTicketQRItemModel, str));
                }
                viewGroup.addView(viewInflate);
                return viewInflate;
            }
            rfq3aa8 = rfq3aa12;
            if (cJRActiveMetroTicketModel.getIsDynamicQR() == null) {
                zPJpxWz(imageView, cJRActiveMetroTicketQRItemModel.getQrCode());
            } else {
                zPJpxWz(imageView, cJRActiveMetroTicketQRItemModel.getQrCode());
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
        if (companion3.eTQUrp()) {
            companion = companion3;
            cJRActiveMetroTicketModel.setBalanceTrip_2(companion.rtsRj(cJRActiveMetroTicketModel).intValue());
        } else {
            companion = companion3;
        }
        companion2 = companion;
        textView5.setText(this.gmzPK.getString(Gyx10a.metro_qr_trip_left, Integer.valueOf(cJRActiveMetroTicketModel.getBalanceTrip_2())));
        i11 = 0;
        textView5.setVisibility(0);
        if ("PENALTY".equalsIgnoreCase(cJRActiveMetroTicketModel.getType())) {
            i12 = 8;
            textView6.setVisibility(8);
            viewFindViewById2.setVisibility(8);
        } else {
            i12 = 8;
            textView6.setVisibility(8);
            viewFindViewById2.setVisibility(8);
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = "0";
        }
        str = str2;
        if (companion2.eTQUrp()) {
            textView6.setVisibility(i12);
            viewFindViewById2.setVisibility(i12);
            textView4.setVisibility(i12);
            viewFindViewById.setVisibility(i12);
        }
        rfq3aa9 = CJRMetroUtils.RFQ3AA8.SVP;
        if (rfq3aa9.getValue().equalsIgnoreCase(cJRActiveMetroTicketModel.getProductType())) {
            rfq3aa10 = CJRMetroUtils.RFQ3AA8.STORE_VALUE;
            if (rfq3aa10.getValue().equalsIgnoreCase(cJRActiveMetroTicketModel.getProductType())) {
                rfq3aa11 = CJRMetroUtils.RFQ3AA8.TP;
                if (rfq3aa11.getValue().equalsIgnoreCase(cJRActiveMetroTicketModel.getProductType())) {
                    textView4.setVisibility(8);
                    viewFindViewById.setVisibility(8);
                    textView7.setText(Gyx10a.metro_mumbai_view_pass_details);
                } else {
                    textView4.setVisibility(8);
                    viewFindViewById.setVisibility(8);
                    textView7.setText(Gyx10a.metro_mumbai_view_pass_details);
                }
            } else {
                textView4.setVisibility(8);
                viewFindViewById.setVisibility(8);
                textView7.setText(Gyx10a.metro_mumbai_view_pass_details);
            }
        } else {
            textView4.setVisibility(8);
            viewFindViewById.setVisibility(8);
            textView7.setText(Gyx10a.metro_mumbai_view_pass_details);
        }
        status = cJRActiveMetroTicketQRItemModel.getStatus();
        status.getClass();
        if (!status.equals("EXPIRED")) {
            frameLayout.setVisibility(0);
            textView6.setVisibility(8);
            viewFindViewById2.setVisibility(8);
            textView2.setText(Gyx10a.metro_mumbai_btn_expired);
        } else if (status.equals("ACTIVE")) {
            frameLayout.setVisibility(0);
            textView2.setText(Gyx10a.metro_mumbai_btn_new_qr);
        } else {
            frameLayout.setVisibility(8);
        }
        if (textView6.getVisibility() == 0) {
            textView6.setOnClickListener(new MY3jR(i10, cJRActiveMetroTicketModel, cJRActiveMetroTicketQRItemModel));
        }
        if (textView7.getVisibility() == 0) {
            textView7.setOnClickListener(new AAnYcst(cJRActiveMetroTicketModel, cJRActiveMetroTicketQRItemModel, str));
        }
        viewGroup.addView(viewInflate);
        return viewInflate;
    }

    public void qLLw0g(Context context, View view, int i10, CJRActiveMetroTicketModel cJRActiveMetroTicketModel, net.one97.paytm.recharge.metro.utils.AAnYcst.InterfaceC1958AAnYcst interfaceC1958AAnYcst) {
        new net.one97.paytm.recharge.metro.utils.AAnYcst(context, interfaceC1958AAnYcst).zDWsfFRp(view).aXYSYCVY(cJRActiveMetroTicketModel);
    }

    @Override // androidx.viewpager.widget.ViewPager.JQAVH
    public void transformPage(View view, float f10) {
        ViewPager viewPager = (ViewPager) view.getParent();
        float left = ((((view.getLeft() - viewPager.getScrollX()) + (view.getMeasuredWidth() / 2)) - (viewPager.getMeasuredWidth() / 2)) * 0.1f) / viewPager.getMeasuredWidth();
        float fAbs = 1.0f - Math.abs(left);
        if (fAbs > 0.0f) {
            view.setScaleX(fAbs);
            view.setScaleY(fAbs);
            view.setTranslationX((-this.xINpNt2d) * left);
        }
    }

    public final void uTIfLNK0(final String str, final String str2, final String str3) {
        p481pm.MY3jR.eszJ2B0a(new Function0() { // from class: Xl.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RFQ3AA8.ivfTYNl(this.njNibPNp, str2, str3, str);
            }
        });
    }

    public final void uYRSwDm(final ImageView imageView, final String str, final Long l10) {
        if (imageView == null) {
            return;
        }
        zPJpxWz(imageView, CJRMetroUtils.eszJ2B0a.aXYSYCVY(str));
        imageView.removeCallbacks(this.cOkM2);
        Runnable runnable = new Runnable() { // from class: Xl.MY3jR
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.uYRSwDm(imageView, str, l10);
            }
        };
        this.cOkM2 = runnable;
        imageView.postDelayed(runnable, l10.longValue());
    }

    public final void yxejkub(int i10, CJRActiveMetroTicketModel cJRActiveMetroTicketModel, CJRActiveMetroTicketQRItemModel cJRActiveMetroTicketQRItemModel) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("show_Cancel_option_Metro", ("EXPIRED".equalsIgnoreCase(cJRActiveMetroTicketQRItemModel.getStatus()) || this.bBHqyf) ? false : true);
        bundle.putString("operator", this.zYD7SXW6);
        bundle.putString(p497q7.SFMiYa.EXTRA_METRO_TICKET_VARIANT, this.xnFvJEz);
        bundle.putInt("extra_intent_item_position", i10);
        bundle.putSerializable("extra.ticket", cJRActiveMetroTicketModel);
        bundle.putSerializable("extra.qr.code", cJRActiveMetroTicketQRItemModel);
        bundle.putBoolean("is_cancellable", this.zigsCJW);
        if (this.dNE3s == null) {
            this.dNE3s = new XbU7b();
        }
        this.dNE3s.setArguments(bundle);
        qLLw0g(this.gmzPK, this.dNE3s.cancelMyTicketLayout, i10, cJRActiveMetroTicketModel, this);
        this.dNE3s.show(((AppCompatActivity) this.gmzPK).getSupportFragmentManager(), XbU7b.class.getSimpleName());
    }

    public RFQ3AA8(Context context, CJRActiveMetroTicketModel cJRActiveMetroTicketModel, String str, boolean z10, String str2, boolean z11, View.OnClickListener onClickListener) {
        this.njNibPNp = Ac.RFQ3AA8.GTM_KEY_MUMBAI_METRO_EVENT_ACTION_NEED_HELP_CLICKED;
        this.vo5p9AUA = "EXPIRED";
        this.ca3iT = null;
        this.gmzPK = context;
        this.zYD7SXW6 = str;
        this.bBHqyf = z10;
        this.fdmP9GD = onClickListener;
        this.zigsCJW = z11;
        this.vskcqLTQ = cJRActiveMetroTicketModel;
        this.pz7TsV = cJRActiveMetroTicketModel.getQrCodes();
        this.xINpNt2d = Ac.MY3jR.eszJ2B0a(180, context);
        this.xnFvJEz = str2;
    }
}
