package com.paytmbank.walletnew;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.passbook.beans.PBCJRTransaction;
import com.paytmbank.walletnew.passbook.search.PassbookSearchActivity;
import com.paytmbank.walletnew.passbook.transactionDetail.PassbookTransactionDetailsActivity;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.walletwrapper.WalletRoboTextView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.CJRActionUrlRequest;
import net.one97.paytm.common.entity.CJRButton;
import net.one97.paytm.common.entity.CJRModalActionUrlRequest;
import net.one97.paytm.common.entity.CJRModalButton;
import net.one97.paytm.common.entity.ExtendedTxnInfo;
import org.json.JSONException;
import org.json.JSONObject;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AYbzSm extends RecyclerView.GU39Hcg implements AJaMBK.MY3jR, View.OnClickListener {
    public final LinkedHashMap bBHqyf;
    public boolean ca3iT;
    public final int dNE3s;
    public int fdmP9GD;
    public ArrayList gmzPK;
    public Dialog i2VlO;
    public final Context njNibPNp;
    public final SparseBooleanArray pz7TsV;
    public KVttp vo5p9AUA;
    public final SparseBooleanArray vskcqLTQ;
    public String xINpNt2d;
    public final Resources zYD7SXW6;
    public RFQ3AA8 zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements DialogInterface.OnClickListener {
        public final /* synthetic */ MwFCYRl vo5p9AUA;

        public GU39Hcg(MwFCYRl mwFCYRl) {
            this.vo5p9AUA = mwFCYRl;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int i10) {
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            dialog.cancel();
            if (p497q7.Lx1jI.eGN7m5(AYbzSm.this.njNibPNp)) {
                HTkVBZ3.eszJ2B0a(AYbzSm.this.njNibPNp).aXYSYCVY(this.vo5p9AUA);
            } else {
                AYbzSm.this.eImdmIyv(this.vo5p9AUA);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Animation.AnimationListener {
        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends RecyclerView.GMtmhHQ {
        public ImageView bBHqyf;
        public RelativeLayout ca3iT;
        public LinearLayout dNE3s;
        public TextView fdmP9GD;
        public TextView gmzPK;
        public LinearLayout i2VlO;
        public TextView njNibPNp;
        public AppCompatImageView pz7TsV;
        public TextView vo5p9AUA;
        public TextView vskcqLTQ;
        public TextView xINpNt2d;
        public TextView zYD7SXW6;
        public LinearLayout zigsCJW;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.zigsCJW = (LinearLayout) itemView.findViewById(IN53Wicu.passbook_extrainfo_foodcards_layout);
            this.njNibPNp = (TextView) itemView.findViewById(IN53Wicu.passbook_send_receive_type_tv);
            this.vo5p9AUA = (TextView) itemView.findViewById(IN53Wicu.passbook_send_receive_name);
            this.gmzPK = (TextView) itemView.findViewById(IN53Wicu.passbook_send_receive_time);
            this.zYD7SXW6 = (TextView) itemView.findViewById(IN53Wicu.passbook_sender_receiver_amount_tv);
            this.pz7TsV = (AppCompatImageView) itemView.findViewById(IN53Wicu.passbook_payer_or_payee_icons_iv);
            this.dNE3s = (LinearLayout) itemView.findViewById(IN53Wicu.passbook_send_receive_lyt_buttons_ll);
            this.i2VlO = (LinearLayout) itemView.findViewById(IN53Wicu.passbook_bus_view_receipt_ll);
            this.ca3iT = (RelativeLayout) itemView.findViewById(IN53Wicu.passbook_entry_row_rl);
            this.bBHqyf = (ImageView) itemView.findViewById(IN53Wicu.passbook_payer_or_payee_ledger_icon_bg_iv);
            this.xINpNt2d = (TextView) itemView.findViewById(IN53Wicu.passbook_send_receive_txn_dsc_2tv);
            this.fdmP9GD = (TextView) itemView.findViewById(IN53Wicu.passbook_send_receive_wallet_ord_id_tv);
            this.vskcqLTQ = (TextView) itemView.findViewById(IN53Wicu.passbook_sender_receiver_txn_status_tv);
        }

        public final LinearLayout bsO5Vo() {
            return this.zigsCJW;
        }

        public final LinearLayout c1pvtY() {
            return this.dNE3s;
        }

        public final RelativeLayout eImdmIyv() {
            return this.ca3iT;
        }

        public final TextView eTQUrp() {
            return this.zYD7SXW6;
        }

        public final TextView fk0tr() {
            return this.fdmP9GD;
        }

        public final TextView jdF33N() {
            return this.njNibPNp;
        }

        public final AppCompatImageView mK94T() {
            return this.pz7TsV;
        }

        public final TextView n84TFkA9() {
            return this.xINpNt2d;
        }

        public final TextView nyeBEo() {
            return this.vo5p9AUA;
        }

        public final LinearLayout sMxPLer() {
            return this.i2VlO;
        }

        public final TextView wtGiK9b() {
            return this.gmzPK;
        }

        public final TextView z3luKc() {
            return this.vskcqLTQ;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements AAnYcst {
        public final /* synthetic */ AYbzSm aXYSYCVY;
        public final /* synthetic */ PBCJRTransaction eLbhX59K;
        public final /* synthetic */ CJRButton eszJ2B0a;

        public N1vNRFSd(CJRButton cJRButton, AYbzSm aYbzSm, PBCJRTransaction pBCJRTransaction) {
            this.eszJ2B0a = cJRButton;
            this.aXYSYCVY = aYbzSm;
            this.eLbhX59K = pBCJRTransaction;
        }

        @Override // com.paytmbank.walletnew.AYbzSm.AAnYcst
        public void a() {
            CJRActionUrlRequest actionUrlRequest = this.eszJ2B0a.getActionUrlRequest();
            Intrinsics.checkNotNullExpressionValue(actionUrlRequest, "getActionUrlRequest(...)");
            JSONObject jSONObjectRJCQt16 = this.aXYSYCVY.rJCQt16(actionUrlRequest);
            AYbzSm aYbzSm = this.aXYSYCVY;
            String actionUrl = this.eszJ2B0a.getActionUrl();
            Intrinsics.checkNotNullExpressionValue(actionUrl, "getActionUrl(...)");
            aYbzSm.myMyVU(actionUrl, jSONObjectRJCQt16, this.eLbhX59K);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends androidx.fragment.app.VVpVRy {
        public Button gmzPK;
        public final AAnYcst njNibPNp;
        public final String vo5p9AUA;
        public WalletRoboTextView xINpNt2d;
        public WalletRoboTextView zYD7SXW6;

        public RFQ3AA8(AAnYcst listener, String amount) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            Intrinsics.checkNotNullParameter(amount, "amount");
            this.njNibPNp = listener;
            this.vo5p9AUA = amount;
        }

        public static final void fNlKEW8(RFQ3AA8 rfq3aa8, View view) {
            rfq3aa8.njNibPNp.a();
            Dialog dialog = rfq3aa8.getDialog();
            Intrinsics.checkNotNull(dialog);
            dialog.dismiss();
        }

        public static final void k1LND7E1(RFQ3AA8 rfq3aa8, View view) {
            Dialog dialog = rfq3aa8.getDialog();
            Intrinsics.checkNotNull(dialog);
            dialog.dismiss();
        }

        public final void a(View view) {
            this.gmzPK = (Button) view.findViewById(IN53Wicu.btn_send_to_bank);
            this.zYD7SXW6 = (WalletRoboTextView) view.findViewById(IN53Wicu.txt4);
            this.xINpNt2d = (WalletRoboTextView) view.findViewById(IN53Wicu.txt2);
            String string = getString(KOcix7AQ.wallet_passbook_wallet_rs);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            WalletRoboTextView walletRoboTextView = this.xINpNt2d;
            if (walletRoboTextView != null) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format(string, Arrays.copyOf(new Object[]{this.vo5p9AUA}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                walletRoboTextView.setText(str);
            }
            Button button = this.gmzPK;
            if (button != null) {
                button.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.Jc3xb
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        AYbzSm.RFQ3AA8.fNlKEW8(this.njNibPNp, view2);
                    }
                });
            }
            WalletRoboTextView walletRoboTextView2 = this.zYD7SXW6;
            if (walletRoboTextView2 != null) {
                walletRoboTextView2.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.XVoLQFl
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        AYbzSm.RFQ3AA8.k1LND7E1(this.njNibPNp, view2);
                    }
                });
            }
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            View viewInflate = inflater.inflate(UpCEL.wallet_pass_alert_dialog_send_to_bank, viewGroup);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            Dialog dialog = getDialog();
            Intrinsics.checkNotNull(dialog);
            Window window = dialog.getWindow();
            Intrinsics.checkNotNull(window);
            window.getAttributes().windowAnimations = G3aFYR0.WalletCustomPincodeDialogAnimation;
            Dialog dialog2 = getDialog();
            Intrinsics.checkNotNull(dialog2);
            Window window2 = dialog2.getWindow();
            Intrinsics.checkNotNull(window2);
            window2.requestFeature(1);
            Dialog dialog3 = getDialog();
            Intrinsics.checkNotNull(dialog3);
            Window window3 = dialog3.getWindow();
            Intrinsics.checkNotNull(window3);
            window3.setBackgroundDrawable(new ColorDrawable(0));
            a(viewInflate);
            return viewInflate;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements AAnYcst {
        public final /* synthetic */ AYbzSm aXYSYCVY;
        public final /* synthetic */ String eLbhX59K;
        public final /* synthetic */ CJRModalButton eszJ2B0a;
        public final /* synthetic */ PBCJRTransaction zDWsfFRp;

        public W7Cnq5(CJRModalButton cJRModalButton, AYbzSm aYbzSm, String str, PBCJRTransaction pBCJRTransaction) {
            this.eszJ2B0a = cJRModalButton;
            this.aXYSYCVY = aYbzSm;
            this.eLbhX59K = str;
            this.zDWsfFRp = pBCJRTransaction;
        }

        @Override // com.paytmbank.walletnew.AYbzSm.AAnYcst
        public void a() {
            CJRModalActionUrlRequest modalActionUrlRequest = this.eszJ2B0a.getModalActionUrlRequest();
            Intrinsics.checkNotNullExpressionValue(modalActionUrlRequest, "getModalActionUrlRequest(...)");
            this.aXYSYCVY.myMyVU(this.eLbhX59K, this.aXYSYCVY.jAM6dcNA(modalActionUrlRequest), this.zDWsfFRp);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements SKLHgO6 {
        public XbU7b() {
        }

        @Override // com.paytmbank.walletnew.SKLHgO6
        public void onErrorResponse(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            AYbzSm aYbzSm = AYbzSm.this;
            Context context = aYbzSm.njNibPNp;
            Intrinsics.checkNotNull(context);
            String string = context.getString(KOcix7AQ.wallet_passbook_error);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = AYbzSm.this.njNibPNp.getString(KOcix7AQ.wallet_passbook_some_went_wrong);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            aYbzSm.kOOHmYh(string, string2);
            AYbzSm.this.baBvqf();
        }
    }

    public AYbzSm(Fragment fragment, ArrayList arrayList, String txnType) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(txnType, "txnType");
        this.xINpNt2d = "";
        this.dNE3s = Build.VERSION.SDK_INT;
        this.bBHqyf = new LinkedHashMap();
        this.njNibPNp = fragment.getActivity();
        if (fragment instanceof KVttp) {
            this.vo5p9AUA = (KVttp) fragment;
        }
        this.gmzPK = arrayList;
        this.zYD7SXW6 = fragment.getResources();
        this.xINpNt2d = txnType;
        this.vskcqLTQ = new SparseBooleanArray();
        this.pz7TsV = new SparseBooleanArray();
        jNLC3lHE((KVttp) fragment, txnType);
    }

    public static final void fIz14cTt(CJRModalButton cJRModalButton, AYbzSm aYbzSm, String str, PBCJRTransaction pBCJRTransaction, Dialog dialog, View view) {
        KVttp kVttp;
        String modalActionUrl = cJRModalButton.getModalActionUrl();
        Intrinsics.checkNotNullExpressionValue(modalActionUrl, "getModalActionUrl(...)");
        String modalActionPage = cJRModalButton.getModalActionPage();
        Intrinsics.checkNotNullExpressionValue(modalActionPage, "getModalActionPage(...)");
        if (StringsKt.equals(modalActionPage, "paytmCash", true)) {
            KVttp kVttp2 = aYbzSm.vo5p9AUA;
            if (kVttp2 != null) {
                Intrinsics.checkNotNull(kVttp2);
                kVttp2.zQo6G(str);
            }
        } else {
            if (TextUtils.isEmpty(cJRModalButton.getName()) || !(StringsKt.equals(cJRModalButton.getName(), "Send to bank", true) || StringsKt.equals(cJRModalButton.getName(), "return to bank", true))) {
                CJRModalActionUrlRequest modalActionUrlRequest = cJRModalButton.getModalActionUrlRequest();
                Intrinsics.checkNotNullExpressionValue(modalActionUrlRequest, "getModalActionUrlRequest(...)");
                aYbzSm.myMyVU(modalActionUrl, aYbzSm.jAM6dcNA(modalActionUrlRequest), pBCJRTransaction);
            } else {
                KVttp kVttp3 = aYbzSm.vo5p9AUA;
                if (kVttp3 != null) {
                    Intrinsics.checkNotNull(kVttp3);
                    if (kVttp3.getActivity() != null) {
                        KVttp kVttp4 = aYbzSm.vo5p9AUA;
                        Intrinsics.checkNotNull(kVttp4);
                        if (!kVttp4.requireActivity().isFinishing()) {
                            KVttp kVttp5 = aYbzSm.vo5p9AUA;
                            Intrinsics.checkNotNull(kVttp5);
                            if (!kVttp5.isDetached()) {
                                try {
                                    RFQ3AA8 rfq3aa8 = new RFQ3AA8(new W7Cnq5(cJRModalButton, aYbzSm, modalActionUrl, pBCJRTransaction), str);
                                    aYbzSm.zigsCJW = rfq3aa8;
                                    Intrinsics.checkNotNull(rfq3aa8);
                                    KVttp kVttp6 = aYbzSm.vo5p9AUA;
                                    Intrinsics.checkNotNull(kVttp6);
                                    FragmentManager childFragmentManager = kVttp6.getChildFragmentManager();
                                    Intrinsics.checkNotNull(childFragmentManager);
                                    rfq3aa8.show(childFragmentManager.rtsRj(), "sendToBankdialog");
                                } catch (Exception unused) {
                                }
                            }
                        }
                    }
                }
            }
            String modalRespAction = cJRModalButton.getModalRespAction();
            Intrinsics.checkNotNullExpressionValue(modalRespAction, "getModalRespAction(...)");
            if (StringsKt.equals(modalRespAction, "RELOAD", true) && (kVttp = aYbzSm.vo5p9AUA) != null) {
                Intrinsics.checkNotNull(kVttp);
                kVttp.mEx3H();
            }
        }
        dialog.dismiss();
    }

    public static final void fk0tr(AYbzSm aYbzSm, String str, View view) {
        aYbzSm.zlPyDfl();
        aYbzSm.d3penA(str);
    }

    public static final void jdF33N(AYbzSm aYbzSm, PBNetworkDataModel pBNetworkDataModel) {
        aYbzSm.baBvqf();
        if (pBNetworkDataModel instanceof ANdw3bYe) {
            ANdw3bYe aNdw3bYe = (ANdw3bYe) pBNetworkDataModel;
            if (StringsKt.equals(aNdw3bYe.getMStatusCode(), "SUCCESS", true)) {
                return;
            }
            KVttp kVttp = aYbzSm.vo5p9AUA;
            Intrinsics.checkNotNull(kVttp);
            String string = kVttp.getString(KOcix7AQ.wallet_passbook_error);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String mStatusMessage = aNdw3bYe.getMStatusMessage();
            if (mStatusMessage == null) {
                mStatusMessage = "";
            }
            aYbzSm.kOOHmYh(string, mStatusMessage);
        }
    }

    public static final void m7KrVcu(p497q7.JmXmcSi jmXmcSi, AYbzSm aYbzSm, PBCJRTransaction pBCJRTransaction, View view) {
        jmXmcSi.cancel();
        Intent intent = new Intent(aYbzSm.njNibPNp, PassbookHelper.getImplListener().getAJROrderSummaryActivityClass());
        intent.putExtra("From", "Order_history");
        intent.putExtra("order_id", pBCJRTransaction.getMTxnDescription1());
        aYbzSm.njNibPNp.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void myMyVU(String str, JSONObject jSONObject, PBCJRTransaction pBCJRTransaction) {
        KVttp kVttp = this.vo5p9AUA;
        if (kVttp != null) {
            Intrinsics.checkNotNull(kVttp);
            kVttp.zECWbFJ(str, jSONObject, pBCJRTransaction);
        }
    }

    public static final void n84TFkA9(Dialog dialog, View view) {
        dialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JSONObject rJCQt16(CJRActionUrlRequest cJRActionUrlRequest) {
        if (cJRActionUrlRequest == null) {
            return null;
        }
        HashMap<Object, Object> request = cJRActionUrlRequest.getRequest();
        Intrinsics.checkNotNullExpressionValue(request, "getRequest(...)");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("request", new JSONObject(request));
            jSONObject.put("ipAddress", cJRActionUrlRequest.getIpAddress());
            jSONObject.put("platformName", cJRActionUrlRequest.getPlatformName());
            jSONObject.put("operationType", cJRActionUrlRequest.getOperationType());
            jSONObject.put("metadata", cJRActionUrlRequest.getMetadata());
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public static final void sVizei(p497q7.JmXmcSi jmXmcSi, View view) {
        jmXmcSi.cancel();
    }

    public static final void wtGiK9b(AYbzSm aYbzSm, int i10, View view) {
        ArrayList arrayList = aYbzSm.gmzPK;
        Intrinsics.checkNotNull(arrayList);
        Object obj = arrayList.get(i10);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        PBCJRTransaction pBCJRTransaction = (PBCJRTransaction) obj;
        String mTxnDesc1 = pBCJRTransaction.getMTxnDesc1();
        if (!(mTxnDesc1 != null ? StringsKt.startsWith$default(mTxnDesc1, "Paytm Order", false, 2, (Object) null) : false) || Intrinsics.areEqual(pBCJRTransaction.getMType(), "7")) {
            PassbookHelper.getImplListener().openCSTOrderIssueClass((AppCompatActivity) aYbzSm.njNibPNp, pBCJRTransaction);
        } else {
            aYbzSm.ceTXybVl(pBCJRTransaction);
        }
    }

    public static final void ydGaB1bU(CJRButton cJRButton, AYbzSm aYbzSm, int i10, Dialog dialog, View view) {
        CJRActionUrlRequest actionUrlRequest = cJRButton.getActionUrlRequest();
        Intrinsics.checkNotNullExpressionValue(actionUrlRequest, "getActionUrlRequest(...)");
        JSONObject jSONObjectRJCQt16 = aYbzSm.rJCQt16(actionUrlRequest);
        String actionUrl = cJRButton.getActionUrl();
        Intrinsics.checkNotNullExpressionValue(actionUrl, "getActionUrl(...)");
        ArrayList arrayList = aYbzSm.gmzPK;
        Intrinsics.checkNotNull(arrayList);
        Object obj = arrayList.get(i10);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        aYbzSm.myMyVU(actionUrl, jSONObjectRJCQt16, (PBCJRTransaction) obj);
        dialog.dismiss();
    }

    public final void aNB31q(CJRButton cJRButton, String str, PBCJRTransaction pBCJRTransaction) {
        Context context;
        if (StringsKt.equals(cJRButton.getAction(), p497q7.SFMiYa.ORDER_SUMMARY_MODAL, true)) {
            wZvYQ(cJRButton, str, pBCJRTransaction);
            return;
        }
        String actionPage = cJRButton.getActionPage();
        Intrinsics.checkNotNullExpressionValue(actionPage, "getActionPage(...)");
        if (StringsKt.equals(actionPage, "paytmCash", true)) {
            KVttp kVttp = this.vo5p9AUA;
            Intrinsics.checkNotNull(kVttp);
            kVttp.zQo6G(str);
        } else if (TextUtils.isEmpty(cJRButton.getButtonName()) || !(StringsKt.equals(cJRButton.getButtonName(), "Send to bank", true) || StringsKt.equals(cJRButton.getButtonName(), "return to bank", true))) {
            CJRActionUrlRequest actionUrlRequest = cJRButton.getActionUrlRequest();
            Intrinsics.checkNotNullExpressionValue(actionUrlRequest, "getActionUrlRequest(...)");
            JSONObject jSONObjectRJCQt16 = rJCQt16(actionUrlRequest);
            String actionUrl = cJRButton.getActionUrl();
            Intrinsics.checkNotNullExpressionValue(actionUrl, "getActionUrl(...)");
            myMyVU(actionUrl, jSONObjectRJCQt16, pBCJRTransaction);
        } else {
            KVttp kVttp2 = this.vo5p9AUA;
            if (kVttp2 != null && kVttp2.getActivity() != null) {
                KVttp kVttp3 = this.vo5p9AUA;
                FragmentActivity fragmentActivityRequireActivity = kVttp3 != null ? kVttp3.requireActivity() : null;
                Intrinsics.checkNotNull(fragmentActivityRequireActivity);
                if (!fragmentActivityRequireActivity.isFinishing()) {
                    KVttp kVttp4 = this.vo5p9AUA;
                    Intrinsics.checkNotNull(kVttp4);
                    if (!kVttp4.isDetached()) {
                        try {
                            RFQ3AA8 rfq3aa8 = new RFQ3AA8(new N1vNRFSd(cJRButton, this, pBCJRTransaction), str);
                            this.zigsCJW = rfq3aa8;
                            Intrinsics.checkNotNull(rfq3aa8);
                            KVttp kVttp5 = this.vo5p9AUA;
                            FragmentManager childFragmentManager = kVttp5 != null ? kVttp5.getChildFragmentManager() : null;
                            Intrinsics.checkNotNull(childFragmentManager);
                            rfq3aa8.show(childFragmentManager.rtsRj(), "sendToBankdialog");
                        } catch (Exception unused) {
                        }
                    }
                }
            }
        }
        String respAction = cJRButton.getRespAction();
        Intrinsics.checkNotNullExpressionValue(respAction, "getRespAction(...)");
        if (!StringsKt.equals(respAction, "RELOAD", true) || (context = this.njNibPNp) == null || (context instanceof PassbookSearchActivity)) {
            return;
        }
        KVttp kVttp6 = this.vo5p9AUA;
        Intrinsics.checkNotNull(kVttp6);
        kVttp6.mEx3H();
    }

    public final Drawable akPTh9t(String txnType) {
        Intrinsics.checkNotNullParameter(txnType, "txnType");
        return rrOpSI(txnType);
    }

    public final void baBvqf() {
        try {
            Dialog dialog = this.i2VlO;
            if (dialog != null) {
                Intrinsics.checkNotNull(dialog);
                if (dialog.isShowing()) {
                    Dialog dialog2 = this.i2VlO;
                    Intrinsics.checkNotNull(dialog2);
                    dialog2.dismiss();
                }
            }
        } catch (Exception unused) {
        }
    }

    public final void bsO5Vo(View view, Context context) {
        int[] iArr = {VxC6IxVA.wallet_pass_tick_transparent};
        if (this.dNE3s >= 16) {
            view.setBackground(zPJpxWz(context, iArr));
        } else {
            view.setBackgroundDrawable(zPJpxWz(context, iArr));
        }
    }

    public final void bzHsCEa(View view, int i10) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.vskcqLTQ.get(i10, false)) {
            View viewFindViewById = view.findViewById(IN53Wicu.passbook_payer_or_payee_ledger_icon_bg_iv);
            view.findViewById(IN53Wicu.passbook_payer_or_payee_icons_iv).setAlpha(1.0f);
            view.setBackgroundResource(GOEop.light_grey);
            Intrinsics.checkNotNull(viewFindViewById);
            bsO5Vo(viewFindViewById, this.njNibPNp);
            return;
        }
        view.setBackgroundResource(GOEop.transparent);
        View viewFindViewById2 = view.findViewById(IN53Wicu.passbook_payer_or_payee_ledger_icon_bg_iv);
        view.findViewById(IN53Wicu.passbook_payer_or_payee_icons_iv).setAlpha(1.0f);
        if (this.dNE3s >= 16) {
            viewFindViewById2.setBackground(this.zYD7SXW6.getDrawable(VxC6IxVA.wallet_pass_circle_border));
        } else {
            viewFindViewById2.setBackgroundDrawable(this.zYD7SXW6.getDrawable(VxC6IxVA.wallet_pass_circle_border));
        }
    }

    public final void c1pvtY(LinearLayout linearLayout, ArrayList arrayList) {
        if (arrayList == null) {
            linearLayout.setVisibility(8);
            return;
        }
        View viewFindViewById = linearLayout.findViewById(IN53Wicu.passbook_extrainfo_foodcards_txn_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        LinearLayout linearLayout2 = (LinearLayout) viewFindViewById;
        linearLayout2.removeAllViews();
        Iterator it2 = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            ExtendedTxnInfo extendedTxnInfo = (ExtendedTxnInfo) it2.next();
            View viewInflate = LayoutInflater.from(this.njNibPNp).inflate(UpCEL.wallet_pass_row_extended_info, (ViewGroup) null, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            View viewFindViewById2 = viewInflate.findViewById(IN53Wicu.wallet_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            TextView textView = (TextView) viewFindViewById2;
            View viewFindViewById3 = viewInflate.findViewById(IN53Wicu.wallet_amount);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            TextView textView2 = (TextView) viewFindViewById3;
            if (!TextUtils.isEmpty(extendedTxnInfo != null ? extendedTxnInfo.getDisplayName() : null)) {
                Context context = this.njNibPNp;
                Intrinsics.checkNotNull(context);
                textView.setText(String.format(context.getResources().getString(KOcix7AQ.wallet_passbook_bullet), extendedTxnInfo != null ? extendedTxnInfo.getDisplayName() : null));
                if (!TextUtils.isEmpty(extendedTxnInfo != null ? extendedTxnInfo.getDisplayName() : null)) {
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String string = this.njNibPNp.getResources().getString(KOcix7AQ.wallet_passbook_simple_amount);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String str = String.format(string, Arrays.copyOf(new Object[]{extendedTxnInfo != null ? Double.valueOf(extendedTxnInfo.getAmount()) : null}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    p497q7.Lx1jI.ovlLw(str, textView2);
                    linearLayout2.addView(viewInflate);
                }
            }
        }
        linearLayout.setVisibility(0);
    }

    public final void ceTXybVl(final PBCJRTransaction pBCJRTransaction) {
        final p497q7.JmXmcSi jmXmcSi = new p497q7.JmXmcSi(this.njNibPNp);
        Context context = this.njNibPNp;
        Intrinsics.checkNotNull(context);
        jmXmcSi.setTitle(context.getString(KOcix7AQ.wallet_passbook_needhelp_dialog_title));
        jmXmcSi.zDWsfFRp(this.njNibPNp.getString(KOcix7AQ.wallet_passbook_contact_us_order_history));
        jmXmcSi.eLbhX59K(-3, this.njNibPNp.getResources().getString(KOcix7AQ.wallet_passbook_go_to_order_history), new View.OnClickListener() { // from class: com.paytmbank.walletnew.M8XAB7gM
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AYbzSm.m7KrVcu(jmXmcSi, this, pBCJRTransaction, view);
            }
        });
        jmXmcSi.setCancelable(true);
        jmXmcSi.show();
    }

    public final void d3penA(String str) {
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
            String strAXYSYCVY = p497q7.Lx1jI.aXYSYCVY(this.njNibPNp, stringFromGTM);
            HashMap map = new HashMap();
            map.put("Content-Type", "application/json");
            map.put("ssotoken", p497q7.VVpVRy.zDWsfFRp(this.njNibPNp));
            map.put("Accept-Encoding", "gzip");
            if (p497q7.Lx1jI.eGN7m5(this.njNibPNp)) {
                HTkVBZ3.eszJ2B0a(this.njNibPNp).aXYSYCVY(new MwFCYRl(strAXYSYCVY, oqgjooY(), hOK23P5(), new ANdw3bYe(), null, map, jSONObject.toString(), PBCommonNetworkCall.MethodType.POST, PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.SILENT, AYbzSm.class.getName()));
            } else {
                eImdmIyv(new MwFCYRl(strAXYSYCVY, oqgjooY(), hOK23P5(), new ANdw3bYe(), null, map, jSONObject.toString(), PBCommonNetworkCall.MethodType.POST, PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.SILENT, AYbzSm.class.getName()));
            }
        }
    }

    @Override // com.paytmbank.walletnew.AJaMBK.MY3jR
    public void dUI84(int i10, final int i11, PBNetworkDataModel pBNetworkDataModel) {
        this.ca3iT = true;
        ArrayList arrayList = this.gmzPK;
        Intrinsics.checkNotNull(arrayList);
        final CJRButton buttonWithTag = ((PBCJRTransaction) arrayList.get(i11)).getButtonWithTag(i10);
        ArrayList arrayList2 = this.gmzPK;
        Intrinsics.checkNotNull(arrayList2);
        String mTxnAmount = ((PBCJRTransaction) arrayList2.get(i11)).getMTxnAmount();
        if (buttonWithTag == null) {
            p497q7.Lx1jI.cSLNcU(RkpDetection.RKP_TAG, "-------->>>>>>error");
            return;
        }
        try {
            ArrayList arrayList3 = this.gmzPK;
            Intrinsics.checkNotNull(arrayList3);
            if (StringsKt.equals("3", ((PBCJRTransaction) arrayList3.get(i11)).getMType(), true)) {
                Context context = this.njNibPNp;
                Intrinsics.checkNotNull(context);
                final Dialog dialog = new Dialog(context);
                dialog.requestWindowFeature(1);
                dialog.setContentView(UpCEL.wallet_pass_dialog_return_to_bank);
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String string = this.njNibPNp.getResources().getString(KOcix7AQ.wallet_passbook_wallet_rs);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str = String.format(string, Arrays.copyOf(new Object[]{mTxnAmount}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                View viewFindViewById = dialog.findViewById(IN53Wicu.dialog_returntobank_amount);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                ((TextView) viewFindViewById).setText(str);
                ((Button) dialog.findViewById(IN53Wicu.dialog_returntobank_positive_action)).setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.YyteyjS
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        AYbzSm.ydGaB1bU(buttonWithTag, this, i11, dialog, view);
                    }
                });
                View viewFindViewById2 = dialog.findViewById(IN53Wicu.dialog_returntobank_negative_action);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
                ((TextView) viewFindViewById2).setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.PE2vz0kR
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        AYbzSm.n84TFkA9(dialog, view);
                    }
                });
                dialog.show();
                return;
            }
        } catch (Exception unused) {
        }
        if (mTxnAmount == null) {
            mTxnAmount = "";
        }
        ArrayList arrayList4 = this.gmzPK;
        Intrinsics.checkNotNull(arrayList4);
        Object obj = arrayList4.get(i11);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        aNB31q(buttonWithTag, mTxnAmount, (PBCJRTransaction) obj);
    }

    public final int dhljW() {
        return this.vskcqLTQ.size();
    }

    public final void eImdmIyv(MwFCYRl mwFCYRl) {
        Context context = this.njNibPNp;
        Intrinsics.checkNotNull(context);
        androidx.appcompat.app.AAnYcst.MY3jR mY3jR = new androidx.appcompat.app.AAnYcst.MY3jR(context);
        mY3jR.setTitle(this.njNibPNp.getString(KOcix7AQ.wallet_passbook_no_connection));
        mY3jR.osx7Pl0E(this.njNibPNp.getResources().getString(KOcix7AQ.wallet_passbook_no_internet));
        mY3jR.qLLw0g(this.njNibPNp.getResources().getString(KOcix7AQ.wallet_passbook_network_retry_yes), new GU39Hcg(mwFCYRl));
        mY3jR.uYRSwDm();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0090 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0092  */
    /* JADX WARN: Code duplicated, block: B:25:0x0097  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x00df  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:56:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:69:0x0100 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0100 A[SYNTHETIC] */
    public final void eTQUrp(MY3jR mY3jR, int i10, PBCJRTransaction pBCJRTransaction) {
        int size;
        String buttonName;
        String actionUrl;
        String buttonName2;
        Context context = this.njNibPNp;
        if (context == null) {
            return;
        }
        int iYRR2N = p497q7.Lx1jI.yRR2N(context);
        int i11 = iYRR2N / 2;
        int iQTUhfZ = p497q7.Lx1jI.qTUhfZ((Activity) this.njNibPNp) - (((i11 * 2) + ((int) (((double) iYRR2N) * 3.5d))) + i11);
        ArrayList<CJRButton> buttonList = pBCJRTransaction.getButtonList();
        mY3jR.c1pvtY().removeAllViews();
        mY3jR.sMxPLer().removeAllViews();
        if (buttonList == null || buttonList.size() <= 0) {
            mY3jR.c1pvtY().setVisibility(8);
            return;
        }
        mY3jR.c1pvtY().setVisibility(0);
        ArrayList arrayList = new ArrayList();
        int size2 = buttonList.size();
        for (int i12 = 0; i12 < size2; i12++) {
            CJRButton cJRButton = buttonList.get(i12);
            String str = "";
            if (!pBCJRTransaction.getMIsBtnEnabled()) {
                size = arrayList.size();
                if (cJRButton != null) {
                    str = buttonName;
                }
                arrayList.add(str);
                if (cJRButton != null) {
                    cJRButton.setButtonTag(size);
                }
            } else if ((cJRButton != null ? cJRButton.getActionUrl() : null) != null) {
                String actionUrl2 = cJRButton.getActionUrl();
                Intrinsics.checkNotNullExpressionValue(actionUrl2, "getActionUrl(...)");
                String lowerCase = actionUrl2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (!StringsKt.endsWith$default(lowerCase, "refundtopg", false, 2, (Object) null) || XrElQq.rtsRj.puVo4fuE(this.njNibPNp)) {
                    if (cJRButton != null) {
                        actionUrl = cJRButton.getActionUrl();
                    } else {
                        actionUrl = null;
                    }
                    if (actionUrl != null && StringsKt.equals(pBCJRTransaction.getMType(), "1", true) && StringsKt.equals(pBCJRTransaction.getMLabel(), "UTS", true)) {
                        mY3jR.sMxPLer().setVisibility(0);
                        LinearLayout linearLayoutSMxPLer = mY3jR.sMxPLer();
                        if (cJRButton == null || (buttonName2 = cJRButton.getButtonName()) == null) {
                            buttonName2 = "";
                        }
                        String mWalletOrderId = pBCJRTransaction.getMWalletOrderId();
                        linearLayoutSMxPLer.addView(qLLw0g(buttonName2, mWalletOrderId != null ? mWalletOrderId : ""));
                    } else if (!pBCJRTransaction.getIsInvoiceProcessed()) {
                        size = arrayList.size();
                        if (cJRButton != null && (buttonName = cJRButton.getButtonName()) != null) {
                            str = buttonName;
                        }
                        arrayList.add(str);
                        if (cJRButton != null) {
                            cJRButton.setButtonTag(size);
                        }
                    } else if (p497q7.IJQvNt.aXYSYCVY(cJRButton != null ? cJRButton.getActionUrl() : null)) {
                        size = arrayList.size();
                        if (cJRButton != null) {
                            str = buttonName;
                        }
                        arrayList.add(str);
                        if (cJRButton != null) {
                            cJRButton.setButtonTag(size);
                        }
                    }
                }
            } else {
                if (cJRButton != null) {
                    actionUrl = cJRButton.getActionUrl();
                } else {
                    actionUrl = null;
                }
                if (actionUrl != null) {
                    if (!pBCJRTransaction.getIsInvoiceProcessed()) {
                        size = arrayList.size();
                        if (cJRButton != null) {
                            str = buttonName;
                        }
                        arrayList.add(str);
                        if (cJRButton != null) {
                            cJRButton.setButtonTag(size);
                        }
                    } else if (p497q7.IJQvNt.aXYSYCVY(cJRButton != null ? cJRButton.getActionUrl() : null)) {
                        size = arrayList.size();
                        if (cJRButton != null) {
                            str = buttonName;
                        }
                        arrayList.add(str);
                        if (cJRButton != null) {
                            cJRButton.setButtonTag(size);
                        }
                    }
                } else if (!pBCJRTransaction.getIsInvoiceProcessed()) {
                    size = arrayList.size();
                    if (cJRButton != null) {
                        str = buttonName;
                    }
                    arrayList.add(str);
                    if (cJRButton != null) {
                        cJRButton.setButtonTag(size);
                    }
                } else if (p497q7.IJQvNt.aXYSYCVY(cJRButton != null ? cJRButton.getActionUrl() : null)) {
                    size = arrayList.size();
                    if (cJRButton != null) {
                        str = buttonName;
                    }
                    arrayList.add(str);
                    if (cJRButton != null) {
                        cJRButton.setButtonTag(size);
                    }
                }
            }
        }
        if (arrayList.size() > 0) {
            new AJaMBK(this.njNibPNp, this, arrayList, mY3jR.c1pvtY(), iQTUhfZ, i10, pBCJRTransaction, "", true);
        } else {
            mY3jR.c1pvtY().setVisibility(8);
        }
    }

    public final void f4bPf(String txntype, Drawable drawable) {
        Intrinsics.checkNotNullParameter(txntype, "txntype");
        if (((Drawable) this.bBHqyf.get(txntype)) == null) {
            this.bBHqyf.put(txntype, drawable);
        }
    }

    public final void gOqrBax(int i10, View view) {
        if (this.vskcqLTQ.get(i10, false)) {
            this.vskcqLTQ.delete(i10);
            if (view != null) {
                view.setBackgroundResource(GOEop.light_grey);
                View viewFindViewById = view.findViewById(IN53Wicu.passbook_payer_or_payee_ledger_icon_bg_iv);
                Intrinsics.checkNotNull(viewFindViewById);
                bsO5Vo(viewFindViewById, this.njNibPNp);
                sMxPLer(viewFindViewById, true);
            }
        } else {
            this.vskcqLTQ.put(i10, true);
            if (view != null) {
                view.setBackgroundResource(GOEop.white);
                View viewFindViewById2 = view.findViewById(IN53Wicu.passbook_payer_or_payee_ledger_icon_bg_iv);
                if (this.dNE3s >= 16) {
                    viewFindViewById2.setBackground(this.zYD7SXW6.getDrawable(VxC6IxVA.wallet_pass_circle_border));
                } else {
                    viewFindViewById2.setBackgroundDrawable(this.zYD7SXW6.getDrawable(VxC6IxVA.wallet_pass_circle_border));
                }
                Intrinsics.checkNotNull(viewFindViewById2);
                sMxPLer(viewFindViewById2, false);
            }
        }
        notifyItemChanged(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: gbFHS2, reason: merged with bridge method [inline-methods] */
    public MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(UpCEL.wallet_pass_passbook_item_row_layout, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new MY3jR(viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        ArrayList arrayList = this.gmzPK;
        if (arrayList == null) {
            return 0;
        }
        Intrinsics.checkNotNull(arrayList);
        if (arrayList.size() <= 0) {
            return 0;
        }
        ArrayList arrayList2 = this.gmzPK;
        Intrinsics.checkNotNull(arrayList2);
        return arrayList2.size();
    }

    public final SKLHgO6 hOK23P5() {
        return new XbU7b();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0072  */
    public final float[] htsFy() {
        float f10;
        ArrayList arrayList = this.gmzPK;
        float f11 = 0.0f;
        if (arrayList != null) {
            Intrinsics.checkNotNull(arrayList);
            if (arrayList.size() > 0) {
                ArrayList arrayList2 = this.gmzPK;
                Intrinsics.checkNotNull(arrayList2);
                int size = arrayList2.size();
                int size2 = this.vskcqLTQ.size();
                f10 = 0.0f;
                float f12 = 0.0f;
                for (int i10 = 0; i10 < size2; i10++) {
                    int iKeyAt = this.vskcqLTQ.keyAt(i10);
                    if (iKeyAt >= size) {
                        break;
                    }
                    ArrayList arrayList3 = this.gmzPK;
                    Intrinsics.checkNotNull(arrayList3);
                    PBCJRTransaction pBCJRTransaction = (PBCJRTransaction) arrayList3.get(iKeyAt);
                    if (pBCJRTransaction == null) {
                        break;
                    }
                    if (StringsKt.equals(pBCJRTransaction.getMTxnType(), "DR", true)) {
                        String mTxnAmount = pBCJRTransaction.getMTxnAmount();
                        f10 += mTxnAmount != null ? Float.parseFloat(mTxnAmount) : 0.0f;
                    } else if (StringsKt.equals(pBCJRTransaction.getMTxnType(), "CR", true)) {
                        String mTxnAmount2 = pBCJRTransaction.getMTxnAmount();
                        f12 += mTxnAmount2 != null ? Float.parseFloat(mTxnAmount2) : 0.0f;
                    }
                }
                f11 = f12;
            } else {
                f10 = 0.0f;
            }
        } else {
            f10 = 0.0f;
        }
        return new float[]{f11, f10, f11 - f10};
    }

    public final JSONObject jAM6dcNA(CJRModalActionUrlRequest cJRModalActionUrlRequest) {
        if (cJRModalActionUrlRequest == null) {
            return null;
        }
        HashMap<Object, Object> request = cJRModalActionUrlRequest.getRequest();
        Intrinsics.checkNotNullExpressionValue(request, "getRequest(...)");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("request", new JSONObject(request));
            jSONObject.put("ipAddress", cJRModalActionUrlRequest.getIpAddress());
            jSONObject.put("platformName", cJRModalActionUrlRequest.getPlatformName());
            jSONObject.put("operationType", cJRModalActionUrlRequest.getOperationType());
            jSONObject.put("metadata", cJRModalActionUrlRequest.getMetadata());
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public final void jNLC3lHE(KVttp kVttp, String str) {
        ArrayList arrayList;
        BZKpDF bZKpDF;
        if (kVttp.fNlKEW8() && (this.njNibPNp instanceof BZKpDF) && (arrayList = this.gmzPK) != null) {
            Intrinsics.checkNotNull(arrayList);
            if (arrayList.size() <= 0 || (bZKpDF = (BZKpDF) ((Activity) this.njNibPNp)) == null) {
                return;
            }
            ArrayList arrayList2 = this.gmzPK;
            Intrinsics.checkNotNull(arrayList2);
            bZKpDF.c(bZKpDF.osx7Pl0E("yyyy-MM-dd HH:mm:ss", "MMMM yyyy", ((PBCJRTransaction) arrayList2.get(0)).getMTxnDate()));
        }
    }

    public final void kOOHmYh(String str, String str2) {
        KVttp kVttp = this.vo5p9AUA;
        if (kVttp != null) {
            Intrinsics.checkNotNull(kVttp);
            if (kVttp.getActivity() != null) {
                KVttp kVttp2 = this.vo5p9AUA;
                Intrinsics.checkNotNull(kVttp2);
                if (kVttp2.isDetached()) {
                    return;
                }
                final p497q7.JmXmcSi jmXmcSi = new p497q7.JmXmcSi(this.njNibPNp);
                if (TextUtils.isEmpty(str)) {
                    Context context = this.njNibPNp;
                    Intrinsics.checkNotNull(context);
                    str = context.getResources().getString(KOcix7AQ.alert);
                }
                Intrinsics.checkNotNull(str);
                jmXmcSi.setTitle(str);
                jmXmcSi.zDWsfFRp(str2);
                Context context2 = this.njNibPNp;
                Intrinsics.checkNotNull(context2);
                jmXmcSi.eLbhX59K(-3, context2.getResources().getString(KOcix7AQ.wallet_passbook_ok), new View.OnClickListener() { // from class: com.paytmbank.walletnew.Ne38DS
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        AYbzSm.sVizei(jmXmcSi, view);
                    }
                });
                jmXmcSi.show();
            }
        }
    }

    public final void mK94T(KVttp kVttp, String str) {
        ArrayList arrayList;
        try {
            Context context = this.njNibPNp;
            if ((context instanceof BZKpDF) && (arrayList = this.gmzPK) != null) {
                Intrinsics.checkNotNull(arrayList);
                if (arrayList.size() > 0) {
                    Intrinsics.checkNotNull(kVttp);
                    kVttp.tGEOvI2(false, str);
                    return;
                }
            }
            ArrayList arrayList2 = this.gmzPK;
            if (arrayList2 != null) {
                Intrinsics.checkNotNull(arrayList2);
                if (arrayList2.size() <= 0) {
                    Intrinsics.checkNotNull(kVttp);
                    kVttp.tGEOvI2(true, str);
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:22:0x00d6  */
    public final void nyeBEo(MY3jR mY3jR, PBCJRTransaction pBCJRTransaction) {
        Drawable drawableAkPTh9t;
        String mTxnType;
        String mTxnDate = pBCJRTransaction.getMTxnDate();
        String string = this.zYD7SXW6.getString(KOcix7AQ.wallet_passbook_wallet_rs);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (this.njNibPNp != null) {
            if (StringsKt.equals(pBCJRTransaction.getMTxnType(), "CR", true)) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format(string, Arrays.copyOf(new Object[]{NUIvmoc.oZ7qYn(pBCJRTransaction.getMTxnAmount())}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                string = " + " + str;
            } else if (StringsKt.equals(pBCJRTransaction.getMTxnType(), "DR", true)) {
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                String str2 = String.format(string, Arrays.copyOf(new Object[]{NUIvmoc.oZ7qYn(pBCJRTransaction.getMTxnAmount())}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                string = " - " + str2;
            }
            Object obj = this.njNibPNp;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.utility.PassbookHelperMethods");
            mTxnDate = ((BZKpDF) obj).osx7Pl0E("yyyy-MM-dd HH:mm:ss", CJRConstants.TIME_FORMAT_PASSBOOK_ROW, mTxnDate);
        }
        if (!StringsKt.equals(this.xINpNt2d, "all", true)) {
            drawableAkPTh9t = akPTh9t(this.xINpNt2d);
        } else if (!StringsKt.equals(pBCJRTransaction.getMTxnType(), "CR", true) || TextUtils.isEmpty(pBCJRTransaction.getMNarration())) {
            mTxnType = pBCJRTransaction.getMTxnType();
            if (mTxnType == null) {
                mTxnType = "";
            }
            drawableAkPTh9t = akPTh9t(mTxnType);
        } else {
            String mNarration = pBCJRTransaction.getMNarration();
            Intrinsics.checkNotNull(mNarration);
            if (StringsKt.contains$default((CharSequence) mNarration, (CharSequence) CJRConstants.ADDED, false, 2, (Object) null)) {
                drawableAkPTh9t = akPTh9t(CJRConstants.CREDIT_ADDED);
            } else {
                mTxnType = pBCJRTransaction.getMTxnType();
                if (mTxnType == null) {
                    mTxnType = "";
                }
                drawableAkPTh9t = akPTh9t(mTxnType);
            }
        }
        mY3jR.wtGiK9b().setCompoundDrawablesWithIntrinsicBounds(drawableAkPTh9t, (Drawable) null, (Drawable) null, (Drawable) null);
        mY3jR.wtGiK9b().setText(mTxnDate);
        mY3jR.eTQUrp().setText(string);
        TextView textViewFk0tr = mY3jR.fk0tr();
        Context context = this.njNibPNp;
        Intrinsics.checkNotNull(context);
        textViewFk0tr.setText(context.getString(KOcix7AQ.wallet_passbook_wallet_txn_id) + " " + pBCJRTransaction.getMWalletOrderId());
        mY3jR.n84TFkA9().setText(pBCJRTransaction.getMTxnDesc2());
        c1pvtY(mY3jR.bsO5Vo(), pBCJRTransaction.getExtendedTxnInfo());
        if (!TextUtils.isEmpty(pBCJRTransaction.getMTxnDesc3())) {
            TextView textViewN84TFkA9 = mY3jR.n84TFkA9();
            CharSequence text = mY3jR.n84TFkA9().getText();
            textViewN84TFkA9.setText(((Object) text) + "\n" + pBCJRTransaction.getMTxnDesc3());
        }
        if (pBCJRTransaction.getMTxnStatus() != null && StringsKt.equals(pBCJRTransaction.getMTxnStatus(), "SUCCESS", true)) {
            mY3jR.z3luKc().setText("");
            return;
        }
        if (pBCJRTransaction.getMTxnStatus() != null && StringsKt.equals(pBCJRTransaction.getMTxnStatus(), "PENDING", true)) {
            mY3jR.z3luKc().setText(pBCJRTransaction.getMTxnStatus());
            mY3jR.z3luKc().setTextColor(this.zYD7SXW6.getColor(GOEop.wallet_status_pending));
            return;
        }
        if (pBCJRTransaction.getMTxnStatus() != null && StringsKt.equals(pBCJRTransaction.getMTxnStatus(), "FAILURE", true)) {
            mY3jR.z3luKc().setText(pBCJRTransaction.getMTxnStatus());
            mY3jR.z3luKc().setTextColor(this.zYD7SXW6.getColor(GOEop.wallet_status_failure));
            return;
        }
        if (pBCJRTransaction.getMTxnStatus() != null && StringsKt.equals(pBCJRTransaction.getMTxnStatus(), CJRConstants.STATUS_REFUND_BACK, true)) {
            mY3jR.z3luKc().setText(pBCJRTransaction.getMTxnStatus());
            mY3jR.z3luKc().setTextColor(this.zYD7SXW6.getColor(GOEop.wallet_status_failure));
        } else if (pBCJRTransaction.getMTxnStatus() == null || !StringsKt.equals(pBCJRTransaction.getMTxnStatus(), CJRConstants.STATUS_REFUND_SUCCESS, true)) {
            mY3jR.z3luKc().setText(pBCJRTransaction.getMTxnStatus());
            mY3jR.z3luKc().setTextColor(this.zYD7SXW6.getColor(GOEop.wallet_status_pending));
        } else {
            mY3jR.z3luKc().setText(pBCJRTransaction.getMTxnStatus());
            mY3jR.z3luKc().setTextColor(this.zYD7SXW6.getColor(GOEop.wallet_passbook_row_status_refundsuccess_color));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: oFBLnx7, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(MY3jR holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (this.njNibPNp == null) {
            return;
        }
        ArrayList arrayList = this.gmzPK;
        Intrinsics.checkNotNull(arrayList);
        Object obj = arrayList.get(i10);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        PBCJRTransaction pBCJRTransaction = (PBCJRTransaction) obj;
        holder.nyeBEo().setText(pBCJRTransaction.getMTxnDesc1());
        holder.jdF33N().setText(pBCJRTransaction.getMNarration());
        if (!TextUtils.isEmpty(pBCJRTransaction.getMImageUrl())) {
            try {
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(this.njNibPNp), pBCJRTransaction.getMImageUrl(), null, 2, null), holder.mK94T(), null, 2, null);
            } catch (Exception unused) {
            }
        }
        if (i10 == 0) {
            boolean z10 = this.njNibPNp instanceof BZKpDF;
        }
        nyeBEo(holder, pBCJRTransaction);
        eTQUrp(holder, i10, pBCJRTransaction);
        holder.sMxPLer().setVisibility(8);
        holder.c1pvtY().setVisibility(0);
        bzHsCEa(holder.eImdmIyv(), i10);
        zDWsfFRp(holder.eImdmIyv(), i10);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        Intrinsics.checkNotNullParameter(v10, "v");
    }

    public final HQRREN oqgjooY() {
        return new HQRREN() { // from class: com.paytmbank.walletnew.YEor8z4
            @Override // com.paytmbank.walletnew.HQRREN
            public final void onResponse(Object obj) {
                AYbzSm.jdF33N(this.njNibPNp, (PBNetworkDataModel) obj);
            }
        };
    }

    public final void oyaOvpOs(int i10, View view) {
        ArrayList arrayList = this.gmzPK;
        if (arrayList != null) {
            Intrinsics.checkNotNull(arrayList);
            if (i10 < arrayList.size()) {
                ArrayList arrayList2 = this.gmzPK;
                Intrinsics.checkNotNull(arrayList2);
                if (TextUtils.isEmpty(((PBCJRTransaction) arrayList2.get(i10)).getMType())) {
                    return;
                }
                if (this.ca3iT) {
                    this.ca3iT = false;
                    return;
                }
                ArrayList arrayList3 = this.gmzPK;
                Intrinsics.checkNotNull(arrayList3);
                Object obj = arrayList3.get(i10);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                Intent intent = new Intent(this.njNibPNp, (Class<?>) PassbookTransactionDetailsActivity.class);
                ArrayList arrayList4 = this.gmzPK;
                Intrinsics.checkNotNull(arrayList4);
                intent.putExtra("passbook_detail_data", (Serializable) arrayList4.get(i10));
                intent.putExtra("EXTENDED_TXN_INFO", pXVfQS());
                Context context = this.njNibPNp;
                Intrinsics.checkNotNull(context);
                context.startActivity(intent);
            }
        }
    }

    public final String pXVfQS() {
        if (Intrinsics.areEqual(this.xINpNt2d, "DR")) {
            return CJRConstants.TAB_PAID;
        }
        if (Intrinsics.areEqual(this.xINpNt2d, "CR")) {
            return "received";
        }
        return Intrinsics.areEqual(this.xINpNt2d, CJRConstants.CREDIT_ADDED) ? CJRConstants.TAB_ADDED : "all";
    }

    public final PBCJRTransaction q1ORKN(int i10) {
        ArrayList arrayList = this.gmzPK;
        if (arrayList == null) {
            return null;
        }
        Intrinsics.checkNotNull(arrayList);
        if (arrayList.size() <= 0 || i10 <= -1) {
            return null;
        }
        ArrayList arrayList2 = this.gmzPK;
        Intrinsics.checkNotNull(arrayList2);
        return (PBCJRTransaction) arrayList2.get(i10);
    }

    public final Button qLLw0g(String str, final String str2) {
        Button button = new Button(this.njNibPNp);
        button.setText(str);
        button.setTag(str);
        Context context = this.njNibPNp;
        Intrinsics.checkNotNull(context);
        button.setTextColor(context.getResources().getColor(GOEop.paytm_blue));
        button.setTextSize(2, 13.0f);
        button.setPadding(8, 0, 8, 0);
        button.setBackgroundColor(0);
        button.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this.njNibPNp, GOEop.wallet_color_blue_passbook_action));
        button.setTypeface(p497q7.D4KLUvX.eszJ2B0a(this.njNibPNp, "Roboto-Medium.ttf"));
        button.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.EhjnFU
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AYbzSm.fk0tr(this.njNibPNp, str2, view);
            }
        });
        return button;
    }

    public final Drawable rrOpSI(String txntype) {
        Intrinsics.checkNotNullParameter(txntype, "txntype");
        Drawable drawable = (Drawable) this.bBHqyf.get(txntype);
        if (drawable == null) {
            if (StringsKt.equals(txntype, "CR", true)) {
                Context context = this.njNibPNp;
                Intrinsics.checkNotNull(context);
                drawable = context.getResources().getDrawable(VxC6IxVA.wallet_pass_money_received);
            } else if (StringsKt.equals(txntype, "DR", true)) {
                Context context2 = this.njNibPNp;
                Intrinsics.checkNotNull(context2);
                drawable = context2.getResources().getDrawable(VxC6IxVA.wallet_pass_money_sent);
            } else if (StringsKt.equals(txntype, CJRConstants.CREDIT_ADDED, true)) {
                Context context3 = this.njNibPNp;
                Intrinsics.checkNotNull(context3);
                drawable = context3.getResources().getDrawable(VxC6IxVA.wallet_pass_money_received);
            }
            f4bPf(txntype, drawable);
        }
        return drawable;
    }

    public final void rtsRj() {
        this.vskcqLTQ.clear();
        notifyDataSetChanged();
    }

    public final void sMxPLer(View view, boolean z10) {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.njNibPNp, W4ATocO.wallet_pass_flip_anim);
        view.startAnimation(animationLoadAnimation);
        animationLoadAnimation.setAnimationListener(new LNd998w());
    }

    public final void sgXstV(ArrayList arrayList) {
        this.gmzPK = arrayList;
        mK94T(this.vo5p9AUA, this.xINpNt2d);
        notifyDataSetChanged();
    }

    public final void wZvYQ(CJRButton cJRButton, final String str, final PBCJRTransaction pBCJRTransaction) {
        Context context = this.njNibPNp;
        Intrinsics.checkNotNull(context);
        final Dialog dialog = new Dialog(context);
        dialog.requestWindowFeature(1);
        dialog.setContentView(UpCEL.wallet_pass_dialog_modal);
        View viewFindViewById = dialog.findViewById(IN53Wicu.title);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) viewFindViewById).setText(cJRButton.getModalButtonHeader());
        View viewFindViewById2 = dialog.findViewById(IN53Wicu.message);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        textView.setText(cJRButton.getModalButtonText());
        textView.setMinWidth(p497q7.Lx1jI.yRR2N(this.njNibPNp) * 14);
        View viewFindViewById3 = dialog.findViewById(IN53Wicu.lyt_btn_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById3;
        ArrayList<CJRModalButton> modalButtonList = cJRButton.getModalButtonList();
        Intrinsics.checkNotNullExpressionValue(modalButtonList, "getModalButtonList(...)");
        linearLayout.removeAllViews();
        Iterator<CJRModalButton> it2 = modalButtonList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            CJRModalButton next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            final CJRModalButton cJRModalButton = next;
            if (cJRModalButton.getModalActionUrlRequest() == null || cJRModalButton.getModalActionUrlRequest().getOperationType() != p497q7.SFMiYa.ORDER_SUMMARY_P2P_TRANSFER) {
                Button button = new Button(this.njNibPNp);
                button.setBackgroundResource(VxC6IxVA.wallet_pass_bg_square_btn_blue);
                button.setTextColor(-1);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                layoutParams.weight = 1.0f;
                button.setLayoutParams(layoutParams);
                button.setText(cJRModalButton.getmModalButtonName());
                button.setTextSize(2, 16.0f);
                p497q7.Lx1jI.ziEMq(this.njNibPNp, button, 0);
                button.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.AqSRMSe
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        AYbzSm.fIz14cTt(cJRModalButton, this, str, pBCJRTransaction, dialog, view);
                    }
                });
                linearLayout.addView(button);
            } else {
                p497q7.Lx1jI.cSLNcU("PVN", "---------->> error");
            }
        }
        dialog.show();
    }

    public final void yiLiUsMh(int i10) {
        this.fdmP9GD = i10;
    }

    public final void zDWsfFRp(View view, final int i10) {
        Intrinsics.checkNotNullParameter(view, "view");
        ArrayList arrayList = this.gmzPK;
        Intrinsics.checkNotNull(arrayList);
        Object obj = arrayList.get(i10);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        PBCJRTransaction pBCJRTransaction = (PBCJRTransaction) obj;
        View viewFindViewById = view.findViewById(IN53Wicu.passbook_extrainfo_btn_need_help_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(IN53Wicu.passbook_extrainfo_btn_receipt_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        ((TextView) viewFindViewById2).setVisibility(8);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.U29Z6dm
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AYbzSm.wtGiK9b(this.njNibPNp, i10, view2);
            }
        });
        if (!this.pz7TsV.get(i10, false)) {
            textView.setVisibility(8);
            View viewFindViewById3 = view.findViewById(IN53Wicu.passbook_send_receive_txn_dsc_2tv);
            View viewFindViewById4 = view.findViewById(IN53Wicu.passbook_send_receive_wallet_ord_id_tv);
            viewFindViewById3.setVisibility(8);
            viewFindViewById4.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        View viewFindViewById5 = view.findViewById(IN53Wicu.passbook_send_receive_txn_dsc_2tv);
        View viewFindViewById6 = view.findViewById(IN53Wicu.passbook_send_receive_wallet_ord_id_tv);
        View viewFindViewById7 = view.findViewById(IN53Wicu.passbook_send_receive_lyt_buttons_ll);
        View viewFindViewById8 = view.findViewById(IN53Wicu.passbook_bus_view_receipt_ll);
        if (TextUtils.isEmpty(pBCJRTransaction.getMTxnDesc2())) {
            viewFindViewById5.setVisibility(8);
        } else {
            viewFindViewById5.setVisibility(0);
        }
        if (TextUtils.isEmpty(pBCJRTransaction.getMWalletOrderId())) {
            viewFindViewById6.setVisibility(8);
        } else {
            viewFindViewById6.setVisibility(0);
        }
        viewFindViewById7.setVisibility(0);
        viewFindViewById8.setVisibility(0);
    }

    public final LayerDrawable zPJpxWz(Context context, int[] layersID) {
        Intrinsics.checkNotNullParameter(layersID, "layersID");
        Intrinsics.checkNotNull(context);
        Resources resources = context.getResources();
        Drawable[] drawableArr = new Drawable[layersID.length];
        int length = layersID.length;
        for (int i10 = 0; i10 < length; i10++) {
            drawableArr[i10] = resources.getDrawable(layersID[i10]);
        }
        return new LayerDrawable(drawableArr);
    }

    public final void zlPyDfl() {
        try {
            if (this.i2VlO == null) {
                XrElQq xrElQq = XrElQq.rtsRj;
                KVttp kVttp = this.vo5p9AUA;
                this.i2VlO = xrElQq.yTRok27e(kVttp != null ? kVttp.getActivity() : null);
            }
            Dialog dialog = this.i2VlO;
            if (dialog != null) {
                Intrinsics.checkNotNull(dialog);
                if (dialog.isShowing()) {
                    return;
                }
                Dialog dialog2 = this.i2VlO;
                Intrinsics.checkNotNull(dialog2);
                dialog2.show();
            }
        } catch (Exception unused) {
        }
    }
}
