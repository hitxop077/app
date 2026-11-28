package com.paytmbank.walletnew;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.android.pd.common.activities.Gje.fhlIYZ;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.coreModel.PBPGTokenList;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.passbook.beans.PBCJRTransaction;
import com.paytmbank.walletnew.passbook.customview.SwipeRevealLayoutPassbook;
import com.paytmbank.walletnew.passbook.mapping.IPassbookListener;
import com.paytmbank.walletnew.passbook.subWallet.WalletLandingPageActivity;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import com.paytmbank.walletnew.walletwrapper.WalletRoboTextView;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.CJRActionUrlRequest;
import net.one97.paytm.common.entity.CJRButton;
import net.one97.paytm.common.entity.ExtendedTxnInfo;
import org.json.JSONException;
import org.json.JSONObject;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class JUsjZy extends RecyclerView.GU39Hcg implements PAZki.MY3jR {
    public LayoutInflater dNE3s;
    public final int fdmP9GD;
    public int gmzPK;
    public com.paytmbank.walletnew.passbook.customview.MY3jR i2VlO;
    public Ncz6mJ njNibPNp;
    public final int pz7TsV;
    public RFQ3AA8 vo5p9AUA;
    public final int vskcqLTQ;
    public ArrayList xINpNt2d;
    public Boolean zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends MY3jR implements AJaMBK.MY3jR {
        public final ImageView bBHqyf;
        public final AppCompatImageView cOkM2;
        public final RelativeLayout ca3iT;
        public final View dNE3s;
        public final RelativeLayout fdmP9GD;
        public final TextView gmzPK;
        public final /* synthetic */ JUsjZy gzG2nSGx;
        public final TextView i2VlO;
        public PBCJRTransaction kEFka3;
        public final WalletRoboTextView lw3QOa;
        public final String nhkrxQ;
        public final TextView njNibPNp;
        public final LinearLayout pz7TsV;
        public final SwipeRevealLayoutPassbook qLTwSRg;
        public final TextView sRtu3PUY;
        public final TextView vo5p9AUA;
        public final LinearLayout vskcqLTQ;
        public final WalletRoboTextView xINpNt2d;
        public final TextView xnFvJEz;
        public final ImageView ytgMq;
        public final TextView zYD7SXW6;
        public final TextView zigsCJW;

        /* JADX INFO: renamed from: com.paytmbank.walletnew.JUsjZy$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class ViewOnTouchListenerC1284AAnYcst implements View.OnTouchListener {
            public final /* synthetic */ JUsjZy njNibPNp;
            public final /* synthetic */ AAnYcst vo5p9AUA;

            public ViewOnTouchListenerC1284AAnYcst(JUsjZy jUsjZy, AAnYcst aAnYcst) {
                this.njNibPNp = jUsjZy;
                this.vo5p9AUA = aAnYcst;
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v10, MotionEvent m10) {
                Intrinsics.checkNotNullParameter(v10, "v");
                Intrinsics.checkNotNullParameter(m10, "m");
                if (m10.getAction() != 0) {
                    return true;
                }
                this.njNibPNp.zPJpxWz().fIz14cTt(this.vo5p9AUA.getPosition(), this.vo5p9AUA.zlPyDfl());
                this.njNibPNp.i2VlO.eLbhX59K(String.valueOf(this.vo5p9AUA.getPosition()));
                return true;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w implements SKLHgO6 {
            public LNd998w() {
            }

            @Override // com.paytmbank.walletnew.SKLHgO6
            public void onErrorResponse(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
                LiQxZ8 liQxZ8 = LiQxZ8.eszJ2B0a;
                Context context = AAnYcst.this.itemView.getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                liQxZ8.eLbhX59K((Activity) context, pBNetworkCustomError, LNd998w.class.getName());
                DI9ngyW1.eszJ2B0a.dUI84();
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements View.OnTouchListener {
            public final /* synthetic */ JUsjZy vo5p9AUA;

            public MY3jR(JUsjZy jUsjZy) {
                this.vo5p9AUA = jUsjZy;
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v10, MotionEvent m10) {
                Intrinsics.checkNotNullParameter(v10, "v");
                Intrinsics.checkNotNullParameter(m10, "m");
                if (m10.getAction() == 0) {
                    AAnYcst aAnYcst = AAnYcst.this;
                    if (aAnYcst.kOOHmYh(aAnYcst.zlPyDfl())) {
                        this.vo5p9AUA.zPJpxWz().m7KrVcu(AAnYcst.this.getPosition(), AAnYcst.this.zlPyDfl());
                    } else {
                        this.vo5p9AUA.zPJpxWz().ydGaB1bU(AAnYcst.this.getPosition(), AAnYcst.this.zlPyDfl());
                    }
                    this.vo5p9AUA.i2VlO.eLbhX59K(String.valueOf(AAnYcst.this.getPosition()));
                }
                return true;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class N1vNRFSd implements PBNetworkCommonApiListener {
            public final /* synthetic */ JSONObject gmzPK;
            public final /* synthetic */ String vo5p9AUA;
            public final /* synthetic */ int zYD7SXW6;

            public N1vNRFSd(String str, JSONObject jSONObject, int i10) {
                this.vo5p9AUA = str;
                this.gmzPK = jSONObject;
                this.zYD7SXW6 = i10;
            }

            @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
            public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
                DI9ngyW1.eszJ2B0a.dUI84();
                LiQxZ8 liQxZ8 = LiQxZ8.eszJ2B0a;
                Context context = AAnYcst.this.itemView.getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                liQxZ8.eLbhX59K((Activity) context, pBNetworkCustomError, N1vNRFSd.class.getName());
                Toast.makeText(AAnYcst.this.itemView.getContext(), "Error", 0).show();
            }

            @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
            public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
                Intrinsics.checkNotNull(pBNetworkDataModel, "null cannot be cast to non-null type com.paytmbank.walletnew.coreModel.PBPGTokenList");
                AAnYcst.this.f4bPf((PBPGTokenList) pBNetworkDataModel, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(JUsjZy jUsjZy, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.gzG2nSGx = jUsjZy;
            View viewFindViewById = itemView.findViewById(IN53Wicu.tagTv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            TextView textView = (TextView) viewFindViewById;
            this.njNibPNp = textView;
            View viewFindViewById2 = itemView.findViewById(IN53Wicu.historyTv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            TextView textView2 = (TextView) viewFindViewById2;
            this.vo5p9AUA = textView2;
            View viewFindViewById3 = itemView.findViewById(IN53Wicu.passbook_send_receive_type_tv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.gmzPK = (TextView) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(IN53Wicu.passbook_send_receive_time);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.zYD7SXW6 = (TextView) viewFindViewById4;
            View viewFindViewById5 = itemView.findViewById(IN53Wicu.passbook_closing_balance);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.xINpNt2d = (WalletRoboTextView) viewFindViewById5;
            View viewFindViewById6 = itemView.findViewById(IN53Wicu.passbook_txn_status_rl);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.fdmP9GD = (RelativeLayout) viewFindViewById6;
            View viewFindViewById7 = itemView.findViewById(IN53Wicu.passbook_bus_view_receipt_ll);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.vskcqLTQ = (LinearLayout) viewFindViewById7;
            View viewFindViewById8 = itemView.findViewById(IN53Wicu.passbook_send_receive_lyt_buttons_ll);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
            this.pz7TsV = (LinearLayout) viewFindViewById8;
            View viewFindViewById9 = itemView.findViewById(IN53Wicu.bottom_separator);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
            this.dNE3s = viewFindViewById9;
            View viewFindViewById10 = itemView.findViewById(IN53Wicu.tagDetailTv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
            this.i2VlO = (TextView) viewFindViewById10;
            View viewFindViewById11 = itemView.findViewById(IN53Wicu.passbook_sender_receiver_txn_status_tv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
            this.zigsCJW = (TextView) viewFindViewById11;
            View viewFindViewById12 = itemView.findViewById(IN53Wicu.passbook_entry_row_detail_rl);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
            this.ca3iT = (RelativeLayout) viewFindViewById12;
            View viewFindViewById13 = itemView.findViewById(IN53Wicu.passbook_txn_status_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
            this.bBHqyf = (ImageView) viewFindViewById13;
            View viewFindViewById14 = itemView.findViewById(IN53Wicu.passbook_sender_receiver_amount_tv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
            this.xnFvJEz = (TextView) viewFindViewById14;
            View viewFindViewById15 = itemView.findViewById(IN53Wicu.passbook_payer_or_payee_icons_iv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
            this.cOkM2 = (AppCompatImageView) viewFindViewById15;
            View viewFindViewById16 = itemView.findViewById(IN53Wicu.payer_payee_icon_with_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
            this.sRtu3PUY = (TextView) viewFindViewById16;
            View viewFindViewById17 = itemView.findViewById(IN53Wicu.on_hold_pause_iv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
            this.ytgMq = (ImageView) viewFindViewById17;
            View viewFindViewById18 = itemView.findViewById(IN53Wicu.passbook_extrainfo_btn_need_help_tv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
            this.lw3QOa = (WalletRoboTextView) viewFindViewById18;
            View viewFindViewById19 = itemView.findViewById(IN53Wicu.swipeBgLayout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "findViewById(...)");
            this.qLTwSRg = (SwipeRevealLayoutPassbook) viewFindViewById19;
            this.nhkrxQ = "##,##,##,##,##,##,##0.00";
            textView.setOnTouchListener(new MY3jR(jUsjZy));
            textView2.setOnTouchListener(new ViewOnTouchListenerC1284AAnYcst(jUsjZy, this));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void aNB31q(PBCJRTransaction pBCJRTransaction, Context context, View view) {
            String mNarration;
            if (Intrinsics.areEqual(pBCJRTransaction.getMTxnType(), "DR") && Intrinsics.areEqual(pBCJRTransaction.getMType(), "22") && (mNarration = pBCJRTransaction.getMNarration()) != null) {
                String string = context.getString(KOcix7AQ.wallet_passbook_auth);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                if (StringsKt.contains((CharSequence) mNarration, (CharSequence) string, true)) {
                    context.startActivity(new Intent(context, (Class<?>) WalletLandingPageActivity.class));
                }
            }
        }

        public static final void ceTXybVl(Context context, AAnYcst aAnYcst, String str, View view) {
            p497q7.Lx1jI.eexffCIX(context, "Please wait");
            aAnYcst.yiLiUsMh(str, context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void d3penA(DialogInterface dialogInterface) {
            if (dialogInterface != null) {
                dialogInterface.dismiss();
            }
        }

        private final void dhljW(PBCJRTransaction pBCJRTransaction, Context context) {
            String subWalletType;
            pBCJRTransaction.getMTxnAmount();
            double d10 = 0.0d;
            if (pBCJRTransaction.getExtendedTxnInfo() != null) {
                ArrayList<ExtendedTxnInfo> extendedTxnInfo = pBCJRTransaction.getExtendedTxnInfo();
                Intrinsics.checkNotNull(extendedTxnInfo);
                if (extendedTxnInfo.size() > 0) {
                    ArrayList<ExtendedTxnInfo> extendedTxnInfo2 = pBCJRTransaction.getExtendedTxnInfo();
                    Intrinsics.checkNotNull(extendedTxnInfo2);
                    int size = extendedTxnInfo2.size();
                    double amount = 0.0d;
                    for (int i10 = 0; i10 < size; i10++) {
                        ArrayList<ExtendedTxnInfo> extendedTxnInfo3 = pBCJRTransaction.getExtendedTxnInfo();
                        Intrinsics.checkNotNull(extendedTxnInfo3);
                        ExtendedTxnInfo extendedTxnInfo4 = extendedTxnInfo3.get(i10);
                        if (extendedTxnInfo4 != null && (subWalletType = extendedTxnInfo4.getSubWalletType()) != null && this.gzG2nSGx.mTWLV() == Integer.parseInt(subWalletType)) {
                            ArrayList<ExtendedTxnInfo> extendedTxnInfo5 = pBCJRTransaction.getExtendedTxnInfo();
                            Intrinsics.checkNotNull(extendedTxnInfo5);
                            ExtendedTxnInfo extendedTxnInfo6 = extendedTxnInfo5.get(i10);
                            amount += extendedTxnInfo6 != null ? extendedTxnInfo6.getAmount() : 0.0d;
                        }
                    }
                    d10 = amount;
                }
            }
            String strSubstring = new DecimalFormat(this.nhkrxQ, DecimalFormatSymbols.getInstance(Locale.ENGLISH)).format(Double.parseDouble(String.valueOf(d10)));
            Intrinsics.checkNotNull(strSubstring);
            if (StringsKt.contains$default((CharSequence) strSubstring, (CharSequence) ".00", false, 2, (Object) null)) {
                Intrinsics.checkNotNull(strSubstring);
                Intrinsics.checkNotNull(strSubstring);
                strSubstring = strSubstring.substring(0, StringsKt.indexOf$default((CharSequence) strSubstring, ".", 0, false, 6, (Object) null));
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            }
            if (StringsKt.contentEquals((CharSequence) pBCJRTransaction.getMTxnType(), (CharSequence) "DR")) {
                this.xnFvJEz.setText(Html.fromHtml("<b>-</b>  ₹<b>" + strSubstring + "</b>", 63));
                this.xnFvJEz.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, GOEop.color_222222));
                return;
            }
            if (StringsKt.contentEquals((CharSequence) pBCJRTransaction.getMTxnType(), (CharSequence) "CR")) {
                this.xnFvJEz.setText(Html.fromHtml("<b>+</b>  ₹<b>" + strSubstring + "</b>", 63));
                this.xnFvJEz.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, GOEop.color_21c17a));
            }
        }

        private final SKLHgO6 eTQUrp(Context context) {
            return new RFQ3AA8(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void egsKh(Context context, PBNetworkDataModel pBNetworkDataModel) {
            p497q7.Lx1jI.um2Aw(context);
            if (pBNetworkDataModel instanceof ANdw3bYe) {
                ANdw3bYe aNdw3bYe = (ANdw3bYe) pBNetworkDataModel;
                String mStatusCode = aNdw3bYe.getMStatusCode();
                if (!TextUtils.isEmpty(mStatusCode)) {
                    Intrinsics.checkNotNull(mStatusCode);
                    if (StringsKt.equals(mStatusCode, "SUCCESS", true)) {
                        return;
                    }
                }
                p497q7.AXWzg4r.jAM6dcNA(context, context.getString(KOcix7AQ.wallet_passbook_error), aNdw3bYe.getMStatusMessage(), new q7.AXWzg4r.U080F() { // from class: com.paytmbank.walletnew.VkogM
                    @Override // q7.AXWzg4r.U080F
                    public final void onDialogDismissed() {
                        JUsjZy.AAnYcst.jdF33N();
                    }
                });
            }
        }

        /* JADX WARN: Code duplicated, block: B:30:0x00b8 A[EDGE_INSN: B:30:0x00b8->B:31:0x00ba BREAK  A[LOOP:0: B:8:0x0032->B:29:0x00b5]] */
        private final void fIz14cTt(PBCJRTransaction pBCJRTransaction, Context context, boolean z10) {
            String str;
            String string = context.getResources().getString(KOcix7AQ.wallet_passbook_closing_balance_rs);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (pBCJRTransaction.getExtendedTxnInfo() == null) {
                str = "";
                break;
            }
            ArrayList<ExtendedTxnInfo> extendedTxnInfo = pBCJRTransaction.getExtendedTxnInfo();
            Intrinsics.checkNotNull(extendedTxnInfo);
            if (extendedTxnInfo.size() > 0 && z10) {
                ArrayList<ExtendedTxnInfo> extendedTxnInfo2 = pBCJRTransaction.getExtendedTxnInfo();
                Intrinsics.checkNotNull(extendedTxnInfo2);
                int size = extendedTxnInfo2.size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size) {
                        str = "";
                        break;
                    }
                    int iMTWLV = this.gzG2nSGx.mTWLV();
                    ArrayList<ExtendedTxnInfo> extendedTxnInfo3 = pBCJRTransaction.getExtendedTxnInfo();
                    Intrinsics.checkNotNull(extendedTxnInfo3);
                    ExtendedTxnInfo extendedTxnInfo4 = extendedTxnInfo3.get(i10);
                    if (iMTWLV == Integer.parseInt(extendedTxnInfo4 != null ? extendedTxnInfo4.getSubWalletType() : null)) {
                        ArrayList<ExtendedTxnInfo> extendedTxnInfo5 = pBCJRTransaction.getExtendedTxnInfo();
                        Intrinsics.checkNotNull(extendedTxnInfo5);
                        ExtendedTxnInfo extendedTxnInfo6 = extendedTxnInfo5.get(i10);
                        if (!TextUtils.isEmpty(extendedTxnInfo6 != null ? extendedTxnInfo6.getClosingBalance() : null)) {
                            ArrayList<ExtendedTxnInfo> extendedTxnInfo7 = pBCJRTransaction.getExtendedTxnInfo();
                            Intrinsics.checkNotNull(extendedTxnInfo7);
                            ExtendedTxnInfo extendedTxnInfo8 = extendedTxnInfo7.get(i10);
                            DecimalFormat decimalFormat = new DecimalFormat(F2eIDhA8.aXYSYCVY(Double.parseDouble(extendedTxnInfo8 != null ? extendedTxnInfo8.getClosingBalance() : null)), DecimalFormatSymbols.getInstance(Locale.ENGLISH));
                            ArrayList<ExtendedTxnInfo> extendedTxnInfo9 = pBCJRTransaction.getExtendedTxnInfo();
                            Intrinsics.checkNotNull(extendedTxnInfo9);
                            ExtendedTxnInfo extendedTxnInfo10 = extendedTxnInfo9.get(i10);
                            str = decimalFormat.format(Double.parseDouble(extendedTxnInfo10 != null ? extendedTxnInfo10.getClosingBalance() : null));
                            break;
                        }
                    }
                    i10++;
                }
            } else {
                str = "";
                break;
            }
            if (!z10) {
                this.xINpNt2d.setVisibility(8);
                return;
            }
            if (TextUtils.isEmpty(str)) {
                this.xINpNt2d.setVisibility(0);
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str2 = String.format(string, Arrays.copyOf(new Object[]{"--.--"}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                this.xINpNt2d.setText(str2);
                return;
            }
            this.xINpNt2d.setVisibility(0);
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str3 = String.format(string, Arrays.copyOf(new Object[]{str}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            this.xINpNt2d.setText(str3);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0089 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:20:0x008b  */
        /* JADX WARN: Code duplicated, block: B:21:0x0090  */
        /* JADX WARN: Code duplicated, block: B:37:0x00cc  */
        /* JADX WARN: Code duplicated, block: B:39:0x00d2 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:40:0x00d4  */
        /* JADX WARN: Code duplicated, block: B:50:0x00f7  */
        /* JADX WARN: Code duplicated, block: B:76:0x0117 A[SYNTHETIC] */
        private final void fk0tr(int i10, PBCJRTransaction pBCJRTransaction, Context context) {
            boolean zEndsWith$default;
            String actionUrl;
            String buttonName;
            String actionUrl2;
            String buttonName2;
            int iYRR2N = p497q7.Lx1jI.yRR2N(context);
            int i11 = iYRR2N / 2;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            int iQTUhfZ = p497q7.Lx1jI.qTUhfZ((Activity) context) - (((i11 * 2) + ((int) (((double) iYRR2N) * 3.5d))) + i11);
            ArrayList<CJRButton> buttonList = pBCJRTransaction.getButtonList();
            this.pz7TsV.removeAllViews();
            this.vskcqLTQ.removeAllViews();
            if (buttonList == null || buttonList.size() <= 0) {
                this.pz7TsV.setVisibility(8);
                return;
            }
            this.pz7TsV.setVisibility(0);
            ArrayList arrayList = new ArrayList();
            int size = buttonList.size();
            for (int i12 = 0; i12 < size; i12++) {
                CJRButton cJRButton = buttonList.get(i12);
                String str = "";
                if (pBCJRTransaction.getMIsBtnEnabled()) {
                    if ((cJRButton != null ? cJRButton.getActionUrl() : null) != null) {
                        String actionUrl3 = cJRButton.getActionUrl();
                        Intrinsics.checkNotNullExpressionValue(actionUrl3, "getActionUrl(...)");
                        String lowerCase = actionUrl3.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        if (!StringsKt.endsWith$default(lowerCase, "refundtopg", false, 2, (Object) null) || XrElQq.rtsRj.puVo4fuE(context)) {
                            if (cJRButton != null) {
                                actionUrl2 = cJRButton.getActionUrl();
                            } else {
                                actionUrl2 = null;
                            }
                            if (actionUrl2 != null && StringsKt.equals(pBCJRTransaction.getMType(), "1", true) && StringsKt.equals(pBCJRTransaction.getMLabel(), "UTS", true)) {
                                this.vskcqLTQ.setVisibility(0);
                                LinearLayout linearLayout = this.vskcqLTQ;
                                if (cJRButton == null || (buttonName2 = cJRButton.getButtonName()) == null) {
                                    buttonName2 = "";
                                }
                                String mWalletOrderId = pBCJRTransaction.getMWalletOrderId();
                                linearLayout.addView(mK94T(buttonName2, mWalletOrderId != null ? mWalletOrderId : "", context));
                            } else if (pBCJRTransaction.getIsInvoiceProcessed()) {
                                if (!p497q7.IJQvNt.aXYSYCVY(cJRButton != null ? cJRButton.getActionUrl() : null)) {
                                }
                            }
                        }
                    } else {
                        if (cJRButton != null) {
                            actionUrl2 = cJRButton.getActionUrl();
                        } else {
                            actionUrl2 = null;
                        }
                        if (actionUrl2 != null) {
                            if (pBCJRTransaction.getIsInvoiceProcessed()) {
                                if (!p497q7.IJQvNt.aXYSYCVY(cJRButton != null ? cJRButton.getActionUrl() : null)) {
                                }
                            }
                        } else if (pBCJRTransaction.getIsInvoiceProcessed()) {
                            if (!p497q7.IJQvNt.aXYSYCVY(cJRButton != null ? cJRButton.getActionUrl() : null)) {
                            }
                        }
                    }
                } else {
                    if (cJRButton == null || (actionUrl = cJRButton.getActionUrl()) == null) {
                        zEndsWith$default = false;
                    } else {
                        String lowerCase2 = actionUrl.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                        if (lowerCase2 != null) {
                            zEndsWith$default = StringsKt.endsWith$default(lowerCase2, "refundtopg", false, 2, (Object) null);
                        } else {
                            zEndsWith$default = false;
                        }
                    }
                    if (zEndsWith$default) {
                        this.pz7TsV.setVisibility(8);
                    }
                }
                int size2 = arrayList.size();
                if (cJRButton != null && (buttonName = cJRButton.getButtonName()) != null) {
                    str = buttonName;
                }
                arrayList.add(str);
                if (cJRButton != null) {
                    cJRButton.setButtonTag(size2);
                }
            }
            if (arrayList.size() > 0) {
                new AJaMBK(context, this, arrayList, this.pz7TsV, iQTUhfZ, i10, pBCJRTransaction, "", true);
            } else {
                this.pz7TsV.setVisibility(8);
            }
        }

        public static final void hOK23P5(JUsjZy jUsjZy, int i10, AAnYcst aAnYcst, PBNetworkDataModel pBNetworkDataModel) {
            Intrinsics.checkNotNull(pBNetworkDataModel, "null cannot be cast to non-null type com.paytmbank.walletnew.coreModel.PBLedgerResponse");
            ANa7XE aNa7XE = (ANa7XE) pBNetworkDataModel;
            if (!Intrinsics.areEqual(aNa7XE.b(), CJRWalletConstants.SEND_MONEY_STATUS_CODE_INSUFFICIENT_BALANCE)) {
                ((PBCJRTransaction) jUsjZy.rtsRj().get(i10)).setmIsBtnEnabled(false);
                jUsjZy.notifyItemChanged(i10);
            }
            p497q7.Lx1jI.vX83xAS8(aAnYcst.itemView.getContext(), null, aNa7XE.a());
            DI9ngyW1.eszJ2B0a.dUI84();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean kOOHmYh(PBCJRTransaction pBCJRTransaction) {
            String tag;
            PBCJRTransaction.MY3jR tagInfo = pBCJRTransaction.getTagInfo();
            if (tagInfo == null || (tag = tagInfo.getTag()) == null) {
                return false;
            }
            return !TextUtils.isEmpty(tag);
        }

        public static final void m7KrVcu(AAnYcst aAnYcst, CJRButton cJRButton, int i10, Dialog dialog, View view) {
            DI9ngyW1 dI9ngyW1 = DI9ngyW1.eszJ2B0a;
            Context context = aAnYcst.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            dI9ngyW1.eLbhX59K(context);
            JSONObject jSONObjectWtGiK9b = aAnYcst.wtGiK9b(cJRButton.getActionUrlRequest());
            String actionUrl = cJRButton.getActionUrl();
            Intrinsics.checkNotNullExpressionValue(actionUrl, "getActionUrl(...)");
            aAnYcst.gOqrBax(actionUrl, jSONObjectWtGiK9b, i10);
            dialog.dismiss();
        }

        private final Button mK94T(String str, final String str2, final Context context) {
            Button button = new Button(context);
            button.setText(str);
            button.setTag(str);
            button.setTextColor(context.getResources().getColor(GOEop.paytm_blue));
            button.setTextSize(2, 13.0f);
            button.setPadding(8, 0, 8, 0);
            button.setBackgroundColor(0);
            button.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, GOEop.wallet_color_blue_passbook_action));
            button.setTypeface(p497q7.D4KLUvX.eszJ2B0a(context, "Roboto-Medium.ttf"));
            button.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.OXJn0R02
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    JUsjZy.AAnYcst.ceTXybVl(context, this, str2, view);
                }
            });
            return button;
        }

        private final String nyeBEo(Context context, PBCJRTransaction pBCJRTransaction) {
            String mTxnType;
            if (TextUtils.isEmpty(pBCJRTransaction != null ? pBCJRTransaction.getMListingNarration() : null) && pBCJRTransaction != null && (mTxnType = pBCJRTransaction.getMTxnType()) != null) {
                if (mTxnType.contentEquals("CR")) {
                    pBCJRTransaction.setmListingNarration(context.getString(KOcix7AQ.wallet_passbook_money_received));
                } else if (mTxnType.contentEquals("DR")) {
                    pBCJRTransaction.setmListingNarration(context.getString(KOcix7AQ.wallet_passbook_money_sent));
                }
            }
            if (pBCJRTransaction != null) {
                return pBCJRTransaction.getMListingNarration();
            }
            return null;
        }

        private final HQRREN oqgjooY(final Context context) {
            return new HQRREN() { // from class: com.paytmbank.walletnew.XUynm
                @Override // com.paytmbank.walletnew.HQRREN
                public final void onResponse(Object obj) {
                    JUsjZy.AAnYcst.egsKh(context, (PBNetworkDataModel) obj);
                }
            };
        }

        private final void pXVfQS(PBCJRTransaction pBCJRTransaction, Context context, boolean z10) {
            String mNarration;
            String mTxnType = pBCJRTransaction.getMTxnType();
            if (pBCJRTransaction.getMTxnStatus() != null && StringsKt.equals(pBCJRTransaction.getMTxnStatus(), "SUCCESS", true)) {
                if (StringsKt.equals(mTxnType, "all", true) && StringsKt.equals(pBCJRTransaction.getMTxnType(), "DR", true) && StringsKt.equals(pBCJRTransaction.getMType(), "22", true) && (mNarration = pBCJRTransaction.getMNarration()) != null) {
                    int i10 = KOcix7AQ.wallet_passbook_auth;
                    String string = context.getString(i10);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    if (StringsKt.contains$default((CharSequence) mNarration, (CharSequence) string, false, 2, (Object) null)) {
                        this.zigsCJW.setText(context.getString(i10));
                        this.zigsCJW.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, GOEop.wallet_status_pending));
                        this.zYD7SXW6.setText(pBCJRTransaction.getMTxnDesc2());
                        this.xINpNt2d.setVisibility(8);
                        this.zigsCJW.setVisibility(8);
                        return;
                    }
                }
                if (z10) {
                    this.xINpNt2d.setVisibility(0);
                }
                this.zigsCJW.setVisibility(8);
                this.zigsCJW.setText("");
                return;
            }
            if (pBCJRTransaction.getMTxnStatus() != null && StringsKt.equals(pBCJRTransaction.getMTxnStatus(), "PENDING", true)) {
                this.fdmP9GD.setVisibility(0);
                this.zigsCJW.setVisibility(0);
                this.zigsCJW.setText("Pending");
                this.zigsCJW.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, GOEop.wallet_status_pending));
                this.bBHqyf.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(context, VxC6IxVA.wallet_pass_txn_status_pending));
                return;
            }
            if (pBCJRTransaction.getMTxnStatus() == null || !StringsKt.equals(pBCJRTransaction.getMTxnStatus(), "FAILURE", true)) {
                if (pBCJRTransaction.getMTxnStatus() != null && StringsKt.equals(pBCJRTransaction.getMTxnStatus(), CJRConstants.STATUS_REFUND_BACK, true)) {
                    this.fdmP9GD.setVisibility(8);
                    return;
                } else if (pBCJRTransaction.getMTxnStatus() == null || !StringsKt.equals(pBCJRTransaction.getMTxnStatus(), CJRConstants.STATUS_REFUND_SUCCESS, true)) {
                    this.fdmP9GD.setVisibility(8);
                    return;
                } else {
                    this.fdmP9GD.setVisibility(8);
                    return;
                }
            }
            String string2 = context.getString(KOcix7AQ.wallet_passbook_wallet_rs_new);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(string2, Arrays.copyOf(new Object[]{pBCJRTransaction.getMTxnAmount()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            this.xnFvJEz.setText(Html.fromHtml("₹<b>" + str + "</b>"));
            this.fdmP9GD.setVisibility(0);
            this.zigsCJW.setVisibility(0);
            this.zigsCJW.setText("Failure");
            this.zigsCJW.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, GOEop.wallet_status_failure));
            this.bBHqyf.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(context, VxC6IxVA.wallet_pass_txn_status_failure));
        }

        public static final void rrOpSI(JUsjZy jUsjZy, int i10, PBCJRTransaction pBCJRTransaction, View view) {
            jUsjZy.zPJpxWz().aNB31q(i10, pBCJRTransaction);
        }

        private final void sgXstV(final PBCJRTransaction pBCJRTransaction, final Context context) {
            String mNarration;
            this.ytgMq.setVisibility(8);
            this.ca3iT.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, GOEop.white));
            this.lw3QOa.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.MchBh
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    JUsjZy.AAnYcst.aNB31q(pBCJRTransaction, context, view);
                }
            });
            if (Intrinsics.areEqual(pBCJRTransaction.getMTxnType(), "DR") && Intrinsics.areEqual(pBCJRTransaction.getMType(), "22") && (mNarration = pBCJRTransaction.getMNarration()) != null) {
                String string = context.getString(KOcix7AQ.wallet_passbook_auth);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                if (StringsKt.contains((CharSequence) mNarration, (CharSequence) string, true)) {
                    this.lw3QOa.setVisibility(0);
                    this.lw3QOa.setText(context.getResources().getString(KOcix7AQ.wallet_passbook_on_hold_txn_text));
                    this.ca3iT.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, GOEop.wallet_color_fafbfb));
                    this.xnFvJEz.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, GOEop.color_b8c2cb));
                    this.ytgMq.setVisibility(0);
                    this.xINpNt2d.setVisibility(8);
                    this.xnFvJEz.setText(Html.fromHtml("₹<b>" + pBCJRTransaction.getMTxnAmount() + "</b>", 63));
                    return;
                }
            }
            this.lw3QOa.setVisibility(8);
        }

        private final void ydGaB1bU(PBCJRTransaction pBCJRTransaction, Context context, int i10) {
            String mNarration;
            this.cOkM2.setImageDrawable(null);
            this.cOkM2.setVisibility(8);
            this.sRtu3PUY.setVisibility(8);
            Integer[] numArr = {Integer.valueOf(fc6oya3h.RFQ3AA8.eLbhX59K(context, GOEop.wallet_color_ffc756)), Integer.valueOf(fc6oya3h.RFQ3AA8.eLbhX59K(context, GOEop.wallet_color_5697ff)), Integer.valueOf(fc6oya3h.RFQ3AA8.eLbhX59K(context, GOEop.wallet_color_7ae3b4)), Integer.valueOf(fc6oya3h.RFQ3AA8.eLbhX59K(context, GOEop.wallet_color_ffa67a))};
            if (pBCJRTransaction.getMType() != null && (Intrinsics.areEqual(pBCJRTransaction.getMType(), "5") || Intrinsics.areEqual(pBCJRTransaction.getMType(), "69"))) {
                if (pBCJRTransaction.getPayeeInitials() == null) {
                    this.sRtu3PUY.setVisibility(8);
                    this.cOkM2.setVisibility(0);
                    if (URLUtil.isValidUrl(pBCJRTransaction.getMImageUrl())) {
                        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context), pBCJRTransaction.getMImageUrl(), null, 2, null).aXYSYCVY().gbFHS2(null, new XbU7b(pBCJRTransaction));
                        return;
                    }
                    return;
                }
                this.cOkM2.setVisibility(8);
                this.sRtu3PUY.setVisibility(0);
                this.sRtu3PUY.setText(pBCJRTransaction.getPayeeInitials());
                Drawable background = this.sRtu3PUY.getBackground();
                Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                ((GradientDrawable) background).setColor(numArr[i10 % 4].intValue());
                return;
            }
            this.sRtu3PUY.setVisibility(8);
            this.cOkM2.setVisibility(0);
            if (URLUtil.isValidUrl(pBCJRTransaction.getMImageUrl())) {
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context), pBCJRTransaction.getMImageUrl(), null, 2, null).aXYSYCVY().gbFHS2(null, new W7Cnq5(pBCJRTransaction));
                return;
            }
            String mTxnType = pBCJRTransaction.getMTxnType();
            if (mTxnType != null && StringsKt.equals(mTxnType, "CR", true)) {
                String mNarration2 = pBCJRTransaction.getMNarration();
                if (mNarration2 == null || !StringsKt.contains$default((CharSequence) mNarration2, (CharSequence) CJRConstants.ADDED, false, 2, (Object) null)) {
                    com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context), CJRConstants.REFUND_MONEY_URL, null, 2, null).oZ7qYn(), this.cOkM2, null, 2, null);
                    return;
                } else {
                    com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context), CJRConstants.ADD_MONEY_URL, null, 2, null).oZ7qYn(), this.cOkM2, null, 2, null);
                    return;
                }
            }
            if (mTxnType == null || !StringsKt.equals(mTxnType, "DR", true)) {
                return;
            }
            if (StringsKt.equals(pBCJRTransaction.getMType(), "22", true) && (mNarration = pBCJRTransaction.getMNarration()) != null) {
                String string = context.getResources().getString(KOcix7AQ.wallet_passbook_auth);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                if (StringsKt.contains$default((CharSequence) mNarration, (CharSequence) string, false, 2, (Object) null)) {
                    this.cOkM2.setImageResource(VxC6IxVA.wallet_pass_ic_on_hold_txn);
                    return;
                }
            }
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context), CJRConstants.SENT_MONEY_URL, null, 2, null).oZ7qYn(), this.cOkM2, null, 2, null);
        }

        private final void yiLiUsMh(String str, Context context) {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("systemTxnId", str);
                jSONObject.put("request", jSONObject2);
                jSONObject.put("platformName", "PayTM");
                jSONObject.put("channel", "WEB");
                jSONObject.put("version", "1.0");
                jSONObject.put("operationType", "WITHDRAW_MONEY");
            } catch (JSONException unused) {
            }
            String stringFromGTM = PassbookHelper.getImplListener().getStringFromGTM("utsGetInvoiceUrl");
            if (stringFromGTM != null) {
                String strAXYSYCVY = p497q7.Lx1jI.aXYSYCVY(context, stringFromGTM);
                HashMap map = new HashMap();
                map.put("Content-Type", "application/json");
                map.put("ssotoken", p497q7.VVpVRy.zDWsfFRp(context));
                map.put("Accept-Encoding", "gzip");
                if (p497q7.Lx1jI.eGN7m5(context)) {
                    HTkVBZ3.eszJ2B0a(context).aXYSYCVY(new MwFCYRl(strAXYSYCVY, oqgjooY(context), eTQUrp(context), new ANdw3bYe(), null, map, jSONObject.toString(), PBCommonNetworkCall.MethodType.POST, PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.SILENT, JUsjZy.class.getName()));
                } else {
                    com.paytmbank.walletnew.RFQ3AA8.rtsRj.p7HVIC(new MwFCYRl(strAXYSYCVY, oqgjooY(context), eTQUrp(context), new ANdw3bYe(), null, map, jSONObject.toString(), PBCommonNetworkCall.MethodType.POST, PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.SILENT, JUsjZy.class.getName()), context, new DialogInterface.OnCancelListener() { // from class: com.paytmbank.walletnew.QbqBB
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            JUsjZy.AAnYcst.d3penA(dialogInterface);
                        }
                    });
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void z3luKc(Dialog dialog, View view) {
            dialog.dismiss();
        }

        public final AppCompatImageView akPTh9t() {
            return this.cOkM2;
        }

        public final SwipeRevealLayoutPassbook baBvqf() {
            return this.qLTwSRg;
        }

        @Override // com.paytmbank.walletnew.AJaMBK.MY3jR
        public void dUI84(int i10, final int i11, PBNetworkDataModel pBNetworkDataModel) {
            final CJRButton buttonWithTag = ((PBCJRTransaction) this.gzG2nSGx.rtsRj().get(i11)).getButtonWithTag(i10);
            String mTxnAmount = ((PBCJRTransaction) this.gzG2nSGx.rtsRj().get(i11)).getMTxnAmount();
            if (buttonWithTag == null) {
                p497q7.Lx1jI.cSLNcU(RkpDetection.RKP_TAG, "-------->>>>>>error");
                return;
            }
            try {
                if (StringsKt.equals(p497q7.SFMiYa.ORDER_ITEM_STATUS_SUCCESSFUL, ((PBCJRTransaction) this.gzG2nSGx.rtsRj().get(i11)).getMType(), true)) {
                    final Dialog dialog = new Dialog(this.itemView.getContext());
                    dialog.requestWindowFeature(1);
                    dialog.setContentView(UpCEL.wallet_pass_dialog_return_to_bank);
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String string = this.itemView.getContext().getResources().getString(KOcix7AQ.wallet_passbook_wallet_rs);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String str = String.format(string, Arrays.copyOf(new Object[]{mTxnAmount}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    ((TextView) dialog.findViewById(IN53Wicu.dialog_returntobank_amount)).setText(str);
                    ((Button) dialog.findViewById(IN53Wicu.dialog_returntobank_positive_action)).setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.Hw0v6YY
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            JUsjZy.AAnYcst.m7KrVcu(this.njNibPNp, buttonWithTag, i11, dialog, view);
                        }
                    });
                    ((TextView) dialog.findViewById(IN53Wicu.dialog_returntobank_negative_action)).setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.ZAHBcMhL
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            JUsjZy.AAnYcst.z3luKc(dialog, view);
                        }
                    });
                    dialog.show();
                }
            } catch (Exception unused) {
            }
        }

        public final void f4bPf(PBPGTokenList pBPGTokenList, String str, JSONObject jSONObject, int i10) {
            String pgToken = PassbookHelper.getImplListener().getPgToken(pBPGTokenList);
            p497q7.Lx1jI.cSLNcU("PVN", "walletSSOToken :: " + pgToken);
            if (TextUtils.isEmpty(pgToken)) {
                DI9ngyW1.eszJ2B0a.dUI84();
                return;
            }
            if (pgToken == null) {
                pgToken = "";
            }
            jNLC3lHE(str, jSONObject, pgToken, i10);
        }

        public final void gOqrBax(String str, JSONObject jSONObject, int i10) {
            if (!p497q7.Lx1jI.eGN7m5(this.itemView.getContext())) {
                p497q7.Lx1jI.vX83xAS8(this.itemView.getContext(), this.itemView.getContext().getString(KOcix7AQ.wallet_passbook_no_connection), this.itemView.getContext().getString(KOcix7AQ.wallet_passbook_no_internet));
                DI9ngyW1.eszJ2B0a.dUI84();
            } else {
                if (TextUtils.isEmpty(AZpXlk8.eszJ2B0a.zDWsfFRp(this.itemView.getContext().getApplicationContext(), "sso_token=", "", true))) {
                    DI9ngyW1.eszJ2B0a.dUI84();
                    return;
                }
                IPassbookListener implListener = PassbookHelper.getImplListener();
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                implListener.getWalletTokenFromJarvis((Activity) context, new N1vNRFSd(str, jSONObject, i10), PBCommonNetworkCall.VerticalId.PB_WALLET);
            }
        }

        public final void htsFy(PBCJRTransaction pBCJRTransaction) {
            Intrinsics.checkNotNullParameter(pBCJRTransaction, "<set-?>");
            this.kEFka3 = pBCJRTransaction;
        }

        public final void jNLC3lHE(String url, JSONObject jSONObject, String walletSsoToken, final int i10) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(walletSsoToken, "walletSsoToken");
            String strIvfTYNl = p497q7.Lx1jI.ivfTYNl(this.itemView.getContext(), url);
            HashMap map = new HashMap();
            map.put("Content-Type", "application/json");
            map.put("ssotoken", walletSsoToken);
            map.put("Accept-Encoding", "gzip");
            String string = jSONObject != null ? jSONObject.toString() : null;
            p497q7.Lx1jI.cSLNcU("PVN", "----> URL ::" + strIvfTYNl);
            Intrinsics.checkNotNull(string);
            p497q7.Lx1jI.cSLNcU("PVN", "----> JSON ::" + string);
            if (URLUtil.isValidUrl(strIvfTYNl)) {
                if (!p497q7.Lx1jI.eGN7m5(this.itemView.getContext())) {
                    p497q7.Lx1jI.vX83xAS8(this.itemView.getContext(), this.itemView.getContext().getString(KOcix7AQ.wallet_passbook_no_connection), this.itemView.getContext().getString(KOcix7AQ.wallet_passbook_no_internet));
                    DI9ngyW1.eszJ2B0a.dUI84();
                } else {
                    HTkVBZ3 hTkVBZ3EszJ2B0a = HTkVBZ3.eszJ2B0a(this.itemView.getContext());
                    final JUsjZy jUsjZy = this.gzG2nSGx;
                    hTkVBZ3EszJ2B0a.aXYSYCVY(new MwFCYRl(strIvfTYNl, new HQRREN() { // from class: com.paytmbank.walletnew.OR6Aav
                        @Override // com.paytmbank.walletnew.HQRREN
                        public final void onResponse(Object obj) {
                            JUsjZy.AAnYcst.hOK23P5(jUsjZy, i10, this, (PBNetworkDataModel) obj);
                        }
                    }, new LNd998w(), new ANa7XE(), null, map, string, PBCommonNetworkCall.MethodType.POST, PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.SILENT, JUsjZy.class.getName()));
                }
            }
        }

        public final void myMyVU(final PBCJRTransaction transaction, final int i10) {
            String tag;
            Intrinsics.checkNotNullParameter(transaction, "transaction");
            Context context = this.itemView.getContext();
            htsFy(transaction);
            if (this.gzG2nSGx.zYD7SXW6 == null) {
                this.gzG2nSGx.zYD7SXW6 = Boolean.valueOf(NaInibRC.rjljd6i().rJCQt16());
            }
            TextView textView = this.gmzPK;
            Intrinsics.checkNotNull(context);
            textView.setText(nyeBEo(context, transaction));
            this.zYD7SXW6.setText(transaction.getFormattedTxnTime());
            this.xINpNt2d.setText("");
            this.fdmP9GD.setVisibility(8);
            Intrinsics.checkNotNull(context);
            dhljW(transaction, context);
            Intrinsics.checkNotNull(context);
            ydGaB1bU(transaction, context, i10);
            Intrinsics.checkNotNull(context);
            Boolean bool = this.gzG2nSGx.zYD7SXW6;
            Intrinsics.checkNotNull(bool);
            fIz14cTt(transaction, context, bool.booleanValue());
            Intrinsics.checkNotNull(context);
            Boolean bool2 = this.gzG2nSGx.zYD7SXW6;
            Intrinsics.checkNotNull(bool2);
            pXVfQS(transaction, context, bool2.booleanValue());
            Intrinsics.checkNotNull(context);
            sgXstV(transaction, context);
            this.vskcqLTQ.setVisibility(8);
            this.pz7TsV.setVisibility(0);
            Intrinsics.checkNotNull(context);
            fk0tr(i10, transaction, context);
            RelativeLayout relativeLayout = this.ca3iT;
            final JUsjZy jUsjZy = this.gzG2nSGx;
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.C0jHj4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    JUsjZy.AAnYcst.rrOpSI(jUsjZy, i10, transaction, view);
                }
            });
            this.dNE3s.setVisibility(0);
            if (kOOHmYh(transaction)) {
                this.njNibPNp.setText(context.getString(KOcix7AQ.wallet_passbook_edit_tag));
            } else {
                this.njNibPNp.setText(context.getString(KOcix7AQ.wallet_passbook_tag_this_payment));
            }
            this.i2VlO.setVisibility(8);
            PBCJRTransaction.MY3jR tagInfo = transaction.getTagInfo();
            if (tagInfo != null && (tag = tagInfo.getTag()) != null && !TextUtils.isEmpty(tag)) {
                this.i2VlO.setVisibility(0);
                this.i2VlO.setText(tag);
            }
            DI9ngyW1 dI9ngyW1 = DI9ngyW1.eszJ2B0a;
            String mType = transaction.getMType();
            if (dI9ngyW1.zDWsfFRp(mType != null ? mType : "")) {
                this.vo5p9AUA.setVisibility(8);
            } else {
                this.vo5p9AUA.setVisibility(0);
            }
        }

        public final void oFBLnx7() {
            this.dNE3s.setVisibility(8);
        }

        public final PBCJRTransaction zlPyDfl() {
            PBCJRTransaction pBCJRTransaction = this.kEFka3;
            if (pBCJRTransaction != null) {
                return pBCJRTransaction;
            }
            Intrinsics.throwUninitializedPropertyAccessException("transaction");
            return null;
        }

        private final JSONObject wtGiK9b(CJRActionUrlRequest cJRActionUrlRequest) {
            if (cJRActionUrlRequest == null) {
                return null;
            }
            HashMap<Object, Object> request = cJRActionUrlRequest.getRequest();
            JSONObject jSONObject = new JSONObject();
            if (request != null) {
                try {
                    jSONObject.put("request", new JSONObject(request));
                } catch (JSONException unused) {
                }
            }
            jSONObject.put("ipAddress", cJRActionUrlRequest.getIpAddress());
            jSONObject.put("platformName", cJRActionUrlRequest.getPlatformName());
            jSONObject.put(fhlIYZ.ljEmddqMrLKr, cJRActionUrlRequest.getOperationType());
            jSONObject.put("metadata", cJRActionUrlRequest.getMetadata());
            return jSONObject;
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 implements SKLHgO6 {
            public final /* synthetic */ Context njNibPNp;

            public RFQ3AA8(Context context) {
                this.njNibPNp = context;
            }

            @Override // com.paytmbank.walletnew.SKLHgO6
            public void onErrorResponse(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
                Context context = this.njNibPNp;
                p497q7.AXWzg4r.jAM6dcNA(context, context.getString(KOcix7AQ.wallet_passbook_error), this.njNibPNp.getString(KOcix7AQ.wallet_passbook_some_went_wrong), new q7.AXWzg4r.U080F() { // from class: com.paytmbank.walletnew.YZea5
                    @Override // q7.AXWzg4r.U080F
                    public final void onDialogDismissed() {
                        JUsjZy.AAnYcst.RFQ3AA8.eszJ2B0a();
                    }
                });
            }

            public static final void eszJ2B0a() {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void jdF33N() {
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class W7Cnq5 implements B7.RFQ3AA8 {
            public final /* synthetic */ PBCJRTransaction aXYSYCVY;

            public W7Cnq5(PBCJRTransaction pBCJRTransaction) {
                this.aXYSYCVY = pBCJRTransaction;
            }

            @Override // B7.RFQ3AA8
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(Bitmap bitmap, B7.LNd998w lNd998w) {
                if (bitmap != null) {
                    try {
                        HPlog.rjljd6i(AAnYcst.this.akPTh9t(), this.aXYSYCVY.getMImageUrl(), HPlog.zPJpxWz(bitmap), 0, 4, null);
                    } catch (Exception e10) {
                        Ac.HicDZW.zDWsfFRp(e10);
                    }
                }
            }

            @Override // B7.RFQ3AA8
            public void onError(Exception exc) {
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class XbU7b implements B7.RFQ3AA8 {
            public final /* synthetic */ PBCJRTransaction aXYSYCVY;

            public XbU7b(PBCJRTransaction pBCJRTransaction) {
                this.aXYSYCVY = pBCJRTransaction;
            }

            @Override // B7.RFQ3AA8
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(Bitmap bitmap, B7.LNd998w lNd998w) {
                if (bitmap != null) {
                    try {
                        HPlog.rjljd6i(AAnYcst.this.akPTh9t(), this.aXYSYCVY.getMImageUrl(), HPlog.zPJpxWz(bitmap), 0, 4, null);
                    } catch (Exception e10) {
                        Ac.HicDZW.zDWsfFRp(e10);
                    }
                }
            }

            @Override // B7.RFQ3AA8
            public void onError(Exception exc) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends MY3jR {
        public final TextView njNibPNp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(IN53Wicu.date);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.njNibPNp = (TextView) viewFindViewById;
        }

        public final void n84TFkA9(PBCJRTransaction transaction) {
            Intrinsics.checkNotNullParameter(transaction, "transaction");
            if (transaction instanceof LIHzAH) {
                this.njNibPNp.setText(((LIHzAH) transaction).f2633a);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends RecyclerView.GMtmhHQ {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        void aNB31q(int i10, PBCJRTransaction pBCJRTransaction);

        void fIz14cTt(int i10, PBCJRTransaction pBCJRTransaction);

        void m7KrVcu(int i10, PBCJRTransaction pBCJRTransaction);

        void ydGaB1bU(int i10, PBCJRTransaction pBCJRTransaction);
    }

    public JUsjZy(Ncz6mJ listener, RFQ3AA8 itemOperationsListener, int i10) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(itemOperationsListener, "itemOperationsListener");
        this.njNibPNp = listener;
        this.vo5p9AUA = itemOperationsListener;
        this.gmzPK = i10;
        this.xINpNt2d = new ArrayList();
        this.vskcqLTQ = 1;
        this.pz7TsV = 2;
        com.paytmbank.walletnew.passbook.customview.MY3jR mY3jR = new com.paytmbank.walletnew.passbook.customview.MY3jR();
        this.i2VlO = mY3jR;
        mY3jR.ivfTYNl(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void jAM6dcNA(JUsjZy jUsjZy, Ref.ObjectRef objectRef) {
        jUsjZy.i2VlO.eLbhX59K((String) objectRef.element);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void q1ORKN(JUsjZy jUsjZy, Ref.ObjectRef objectRef) {
        jUsjZy.i2VlO.osx7Pl0E((String) objectRef.element);
    }

    @Override // com.paytmbank.walletnew.PAZki.MY3jR
    public boolean a(int i10) {
        try {
            return this.xINpNt2d.get(i10) instanceof LIHzAH;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        ArrayList arrayList = this.xINpNt2d;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        return this.xINpNt2d.get(i10) instanceof LIHzAH ? this.fdmP9GD : this.vskcqLTQ;
    }

    public final int mTWLV() {
        return this.gmzPK;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: n84TFkA9, reason: merged with bridge method [inline-methods] */
    public MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.dNE3s = LayoutInflater.from(parent.getContext());
        LayoutInflater layoutInflater = null;
        if (i10 == this.fdmP9GD) {
            LayoutInflater layoutInflater2 = this.dNE3s;
            if (layoutInflater2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mInflater");
            } else {
                layoutInflater = layoutInflater2;
            }
            View viewInflate = layoutInflater.inflate(UpCEL.wallet_pass_new_search_header_item, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new LNd998w(viewInflate);
        }
        LayoutInflater layoutInflater3 = this.dNE3s;
        if (layoutInflater3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInflater");
            layoutInflater3 = null;
        }
        View viewInflate2 = layoutInflater3.inflate(UpCEL.wallet_pass_subwallet_txn_item_layout, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate2, "inflate(...)");
        return new AAnYcst(this, viewInflate2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ baseTransactionsHolder, int i10) {
        Intrinsics.checkNotNullParameter(baseTransactionsHolder, "baseTransactionsHolder");
        Object obj = this.xINpNt2d.get(i10);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        PBCJRTransaction pBCJRTransaction = (PBCJRTransaction) obj;
        if (baseTransactionsHolder instanceof AAnYcst) {
            AAnYcst aAnYcst = (AAnYcst) baseTransactionsHolder;
            aAnYcst.myMyVU(pBCJRTransaction, i10);
            int i11 = i10 + 1;
            if (i11 < this.xINpNt2d.size() - 1) {
                if (this.xINpNt2d.get(i11) instanceof LIHzAH) {
                    aAnYcst.oFBLnx7();
                }
            } else if (i11 == this.xINpNt2d.size()) {
                aAnYcst.oFBLnx7();
            }
            this.i2VlO.aXYSYCVY(aAnYcst.baBvqf(), String.valueOf(aAnYcst.getAdapterPosition()));
        } else if (baseTransactionsHolder instanceof LNd998w) {
            ((LNd998w) baseTransactionsHolder).n84TFkA9(pBCJRTransaction);
        }
        if (i10 == (this.xINpNt2d.size() - 1) - this.pz7TsV) {
            this.xINpNt2d.size();
            this.njNibPNp.onLoadMore();
        }
    }

    public final void oyaOvpOs() {
        if (PassbookHelper.getImplListener().getApplicationContext() == null) {
            return;
        }
        AZpXlk8 aZpXlk8 = AZpXlk8.eszJ2B0a;
        Context applicationContext = PassbookHelper.getImplListener().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        if (aZpXlk8.osx7Pl0E(applicationContext, CJRConstants.KEY_IS_ANIMATION_SHOWN, false, true)) {
            return;
        }
        Context applicationContext2 = PassbookHelper.getImplListener().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext2);
        aZpXlk8.qLLw0g(applicationContext2, CJRConstants.KEY_IS_ANIMATION_SHOWN, true, true);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "1";
        Handler handler = new Handler();
        handler.postDelayed(new Runnable() { // from class: com.paytmbank.walletnew.RG1JX
            @Override // java.lang.Runnable
            public final void run() {
                JUsjZy.q1ORKN(this.njNibPNp, objectRef);
            }
        }, 1000L);
        handler.postDelayed(new Runnable() { // from class: com.paytmbank.walletnew.SmESs
            @Override // java.lang.Runnable
            public final void run() {
                JUsjZy.jAM6dcNA(this.njNibPNp, objectRef);
            }
        }, 2000L);
    }

    public final ArrayList rtsRj() {
        return this.xINpNt2d;
    }

    public final void uTIfLNK0(ArrayList arrayList) {
        if (arrayList != null) {
            this.xINpNt2d = arrayList;
            notifyDataSetChanged();
            oyaOvpOs();
        }
    }

    @Override // com.paytmbank.walletnew.PAZki.MY3jR
    public int uYRSwDm(int i10) {
        return (this.xINpNt2d.isEmpty() || this.xINpNt2d.size() <= i10 || !(this.xINpNt2d.get(i10) instanceof LIHzAH)) ? UpCEL.wallet_pass_subwallet_txn_item_layout : UpCEL.wallet_pass_new_search_header_item;
    }

    @Override // com.paytmbank.walletnew.PAZki.MY3jR
    public int yxejkub(int i10) {
        while (!a(i10)) {
            i10--;
            if (i10 < 0) {
                return 0;
            }
        }
        return i10;
    }

    @Override // com.paytmbank.walletnew.PAZki.MY3jR
    public void zDWsfFRp(View header, int i10) {
        Intrinsics.checkNotNullParameter(header, "header");
        TextView textView = (TextView) header.findViewById(IN53Wicu.date);
        Object obj = this.xINpNt2d.get(i10);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.subWallet.model.TransactionHeader");
        textView.setText(((LIHzAH) obj).f2633a);
    }

    public final RFQ3AA8 zPJpxWz() {
        return this.vo5p9AUA;
    }
}
