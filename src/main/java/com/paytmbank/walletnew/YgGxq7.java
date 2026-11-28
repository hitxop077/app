package com.paytmbank.walletnew;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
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
public final class YgGxq7 extends RecyclerView.GU39Hcg implements PAZki.MY3jR {
    public LayoutInflater dNE3s;
    public final int fdmP9GD;
    public int gmzPK;
    public com.paytmbank.walletnew.passbook.customview.MY3jR i2VlO;
    public RFQ3AA8 njNibPNp;
    public final int pz7TsV;
    public LNd998w vo5p9AUA;
    public final int vskcqLTQ;
    public ArrayList xINpNt2d;
    public Boolean zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w {
        void aNB31q(int i10, PBCJRTransaction pBCJRTransaction);

        void fIz14cTt(int i10, PBCJRTransaction pBCJRTransaction);

        void m7KrVcu(int i10, PBCJRTransaction pBCJRTransaction);

        void ydGaB1bU(int i10, PBCJRTransaction pBCJRTransaction);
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
    public static final class N1vNRFSd extends MY3jR {
        public final TextView njNibPNp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(View itemView) {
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
    public interface RFQ3AA8 {
        void onLoadMore();
    }

    public YgGxq7(RFQ3AA8 listener, LNd998w itemOperationsListener, int i10) {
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
    public static final void jAM6dcNA(YgGxq7 ygGxq7, Ref.ObjectRef objectRef) {
        ygGxq7.i2VlO.eLbhX59K((String) objectRef.element);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void q1ORKN(YgGxq7 ygGxq7, Ref.ObjectRef objectRef) {
        ygGxq7.i2VlO.osx7Pl0E((String) objectRef.element);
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
    /* JADX INFO: renamed from: bsO5Vo, reason: merged with bridge method [inline-methods] */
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
            return new N1vNRFSd(viewInflate);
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
    public void onBindViewHolder(MY3jR baseTransactionsHolder, int i10) {
        Intrinsics.checkNotNullParameter(baseTransactionsHolder, "baseTransactionsHolder");
        Object obj = this.xINpNt2d.get(i10);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        PBCJRTransaction pBCJRTransaction = (PBCJRTransaction) obj;
        if (baseTransactionsHolder instanceof AAnYcst) {
            AAnYcst aAnYcst = (AAnYcst) baseTransactionsHolder;
            aAnYcst.z3luKc(pBCJRTransaction, i10);
            int i11 = i10 + 1;
            if (i11 < this.xINpNt2d.size() - 1) {
                if (this.xINpNt2d.get(i11) instanceof LIHzAH) {
                    aAnYcst.oqgjooY();
                }
            } else if (i11 == this.xINpNt2d.size()) {
                aAnYcst.oqgjooY();
            }
            this.i2VlO.aXYSYCVY(aAnYcst.gOqrBax(), String.valueOf(aAnYcst.getAdapterPosition()));
        } else if (baseTransactionsHolder instanceof N1vNRFSd) {
            ((N1vNRFSd) baseTransactionsHolder).n84TFkA9(pBCJRTransaction);
        }
        if (i10 == (this.xINpNt2d.size() - 1) - this.pz7TsV) {
            this.njNibPNp.onLoadMore();
        }
    }

    public final void oyaOvpOs() {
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
        handler.postDelayed(new Runnable() { // from class: com.paytmbank.walletnew.GYPyLVn
            @Override // java.lang.Runnable
            public final void run() {
                YgGxq7.q1ORKN(this.njNibPNp, objectRef);
            }
        }, 1000L);
        handler.postDelayed(new Runnable() { // from class: com.paytmbank.walletnew.IfQSmVbk
            @Override // java.lang.Runnable
            public final void run() {
                YgGxq7.jAM6dcNA(this.njNibPNp, objectRef);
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
        return this.xINpNt2d.get(i10) instanceof LIHzAH ? UpCEL.wallet_pass_new_search_header_item : UpCEL.wallet_pass_subwallet_txn_item_layout;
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

    public final LNd998w zPJpxWz() {
        return this.vo5p9AUA;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends MY3jR implements AJaMBK.MY3jR {
        public final ImageView bBHqyf;
        public final AppCompatImageView cOkM2;
        public final RelativeLayout ca3iT;
        public final View dNE3s;
        public final RelativeLayout fdmP9GD;
        public final TextView gmzPK;
        public final /* synthetic */ YgGxq7 gzG2nSGx;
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

        /* JADX INFO: renamed from: com.paytmbank.walletnew.YgGxq7$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class ViewOnTouchListenerC1290AAnYcst implements View.OnTouchListener {
            public final /* synthetic */ YgGxq7 njNibPNp;
            public final /* synthetic */ AAnYcst vo5p9AUA;

            public ViewOnTouchListenerC1290AAnYcst(YgGxq7 ygGxq7, AAnYcst aAnYcst) {
                this.njNibPNp = ygGxq7;
                this.vo5p9AUA = aAnYcst;
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v10, MotionEvent m10) {
                Intrinsics.checkNotNullParameter(v10, "v");
                Intrinsics.checkNotNullParameter(m10, "m");
                if (m10.getAction() != 0) {
                    return true;
                }
                this.njNibPNp.zPJpxWz().fIz14cTt(this.vo5p9AUA.getPosition(), this.vo5p9AUA.akPTh9t());
                this.njNibPNp.i2VlO.eLbhX59K(String.valueOf(this.vo5p9AUA.getPosition()));
                return true;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements View.OnTouchListener {
            public final /* synthetic */ YgGxq7 vo5p9AUA;

            public MY3jR(YgGxq7 ygGxq7) {
                this.vo5p9AUA = ygGxq7;
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v10, MotionEvent m10) {
                Intrinsics.checkNotNullParameter(v10, "v");
                Intrinsics.checkNotNullParameter(m10, "m");
                if (m10.getAction() == 0) {
                    AAnYcst aAnYcst = AAnYcst.this;
                    if (aAnYcst.rrOpSI(aAnYcst.akPTh9t())) {
                        this.vo5p9AUA.zPJpxWz().m7KrVcu(AAnYcst.this.getPosition(), AAnYcst.this.akPTh9t());
                    } else {
                        this.vo5p9AUA.zPJpxWz().ydGaB1bU(AAnYcst.this.getPosition(), AAnYcst.this.akPTh9t());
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

            public N1vNRFSd(String str, JSONObject jSONObject) {
                this.vo5p9AUA = str;
                this.gmzPK = jSONObject;
            }

            @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
            public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
                Toast.makeText(AAnYcst.this.itemView.getContext(), "Errror", 0).show();
            }

            @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
            public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
                Intrinsics.checkNotNull(pBNetworkDataModel, "null cannot be cast to non-null type com.paytmbank.walletnew.coreModel.PBPGTokenList");
                AAnYcst.this.fk0tr((PBPGTokenList) pBNetworkDataModel, this.vo5p9AUA, this.gmzPK);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(YgGxq7 ygGxq7, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.gzG2nSGx = ygGxq7;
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
            textView.setOnTouchListener(new MY3jR(ygGxq7));
            textView2.setOnTouchListener(new ViewOnTouchListenerC1290AAnYcst(ygGxq7, this));
        }

        public static final void d3penA(PBCJRTransaction pBCJRTransaction, Context context, View view) {
            if (Intrinsics.areEqual(pBCJRTransaction.getMTxnType(), "DR") && Intrinsics.areEqual(pBCJRTransaction.getMType(), "22")) {
                String mNarration = pBCJRTransaction.getMNarration();
                Intrinsics.checkNotNull(mNarration);
                String string = context.getString(KOcix7AQ.wallet_passbook_auth);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                if (StringsKt.contains$default((CharSequence) mNarration, (CharSequence) string, false, 2, (Object) null)) {
                    context.startActivity(new Intent(context, (Class<?>) WalletLandingPageActivity.class));
                }
            }
        }

        public static final void eTQUrp(Dialog dialog, View view) {
            dialog.dismiss();
        }

        public static final void jdF33N(DialogInterface dialogInterface) {
            if (dialogInterface != null) {
                dialogInterface.dismiss();
            }
        }

        public static final void m7KrVcu(CJRButton cJRButton, AAnYcst aAnYcst, YgGxq7 ygGxq7, int i10, Dialog dialog, View view) {
            JSONObject jSONObjectC1pvtY = aAnYcst.c1pvtY(cJRButton.getActionUrlRequest());
            String actionUrl = cJRButton.getActionUrl();
            Intrinsics.checkNotNullExpressionValue(actionUrl, "getActionUrl(...)");
            Object obj = ygGxq7.rtsRj().get(i10);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            aAnYcst.fIz14cTt(actionUrl, jSONObjectC1pvtY, (PBCJRTransaction) obj);
            dialog.dismiss();
        }

        public static final void myMyVU(AAnYcst aAnYcst, PBNetworkDataModel pBNetworkDataModel) {
            Intrinsics.checkNotNull(pBNetworkDataModel, "null cannot be cast to non-null type com.paytmbank.walletnew.coreModel.PBLedgerResponse");
            p497q7.Lx1jI.vX83xAS8(aAnYcst.itemView.getContext(), null, ((ANa7XE) pBNetworkDataModel).a());
        }

        public static final void nyeBEo(Context context, PBNetworkDataModel pBNetworkDataModel) {
            p497q7.Lx1jI.um2Aw(context);
            if (pBNetworkDataModel instanceof ANdw3bYe) {
                ANdw3bYe aNdw3bYe = (ANdw3bYe) pBNetworkDataModel;
                if (StringsKt.equals(aNdw3bYe.getMStatusCode(), "SUCCESS", true)) {
                    return;
                }
                p497q7.AXWzg4r.jAM6dcNA(context, context.getString(KOcix7AQ.wallet_passbook_error), aNdw3bYe.getMStatusMessage(), new q7.AXWzg4r.U080F() { // from class: com.paytmbank.walletnew.RlMDU2Hg
                    @Override // q7.AXWzg4r.U080F
                    public final void onDialogDismissed() {
                        YgGxq7.AAnYcst.eImdmIyv();
                    }
                });
            }
        }

        public static final void wtGiK9b(Context context, AAnYcst aAnYcst, String str, View view) {
            p497q7.Lx1jI.eexffCIX(context, "Please wait");
            aAnYcst.aNB31q(str, context);
        }

        public static final void ydGaB1bU(YgGxq7 ygGxq7, int i10, PBCJRTransaction pBCJRTransaction, View view) {
            ygGxq7.zPJpxWz().aNB31q(i10, pBCJRTransaction);
        }

        public final void aNB31q(String str, Context context) {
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
                    HTkVBZ3.eszJ2B0a(context).aXYSYCVY(new MwFCYRl(strAXYSYCVY, yiLiUsMh(context), bsO5Vo(context), new ANdw3bYe(), null, map, jSONObject.toString(), PBCommonNetworkCall.MethodType.POST, PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.SILENT, YgGxq7.class.getName()));
                } else {
                    com.paytmbank.walletnew.RFQ3AA8.rtsRj.p7HVIC(new MwFCYRl(strAXYSYCVY, yiLiUsMh(context), bsO5Vo(context), new ANdw3bYe(), null, map, jSONObject.toString(), PBCommonNetworkCall.MethodType.POST, PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.SILENT, "PassbookEntrysRecyclerAdapter"), context, new DialogInterface.OnCancelListener() { // from class: com.paytmbank.walletnew.CW5GW
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            YgGxq7.AAnYcst.jdF33N(dialogInterface);
                        }
                    });
                }
            }
        }

        public final PBCJRTransaction akPTh9t() {
            PBCJRTransaction pBCJRTransaction = this.kEFka3;
            if (pBCJRTransaction != null) {
                return pBCJRTransaction;
            }
            Intrinsics.throwUninitializedPropertyAccessException("transaction");
            return null;
        }

        public final SKLHgO6 bsO5Vo(Context context) {
            return new RFQ3AA8(context);
        }

        public final JSONObject c1pvtY(CJRActionUrlRequest cJRActionUrlRequest) {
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
            jSONObject.put("operationType", cJRActionUrlRequest.getOperationType());
            jSONObject.put("metadata", cJRActionUrlRequest.getMetadata());
            return jSONObject;
        }

        public final void ceTXybVl(PBCJRTransaction pBCJRTransaction, Context context, int i10) {
            this.cOkM2.setImageDrawable(null);
            this.cOkM2.setVisibility(8);
            this.sRtu3PUY.setVisibility(8);
            Integer[] numArr = {Integer.valueOf(fc6oya3h.RFQ3AA8.eLbhX59K(context, GOEop.wallet_color_ffc756)), Integer.valueOf(fc6oya3h.RFQ3AA8.eLbhX59K(context, GOEop.wallet_color_5697ff)), Integer.valueOf(fc6oya3h.RFQ3AA8.eLbhX59K(context, GOEop.wallet_color_7ae3b4)), Integer.valueOf(fc6oya3h.RFQ3AA8.eLbhX59K(context, GOEop.wallet_color_ffa67a))};
            if (pBCJRTransaction.getMType() != null && (Intrinsics.areEqual(pBCJRTransaction.getMType(), "5") || Intrinsics.areEqual(pBCJRTransaction.getMType(), "69"))) {
                if (pBCJRTransaction.getPayeeInitials() == null) {
                    this.sRtu3PUY.setVisibility(8);
                    this.cOkM2.setVisibility(0);
                    if (URLUtil.isValidUrl(pBCJRTransaction.getMImageUrl())) {
                        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context), pBCJRTransaction.getMImageUrl(), null, 2, null).oZ7qYn(), this.cOkM2, null, 2, null);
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
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context), pBCJRTransaction.getMImageUrl(), null, 2, null).oZ7qYn(), this.cOkM2, null, 2, null);
                return;
            }
            String mTxnType = pBCJRTransaction.getMTxnType();
            if (mTxnType != null && StringsKt.equals(mTxnType, "CR", true)) {
                if (pBCJRTransaction.getMNarration() != null) {
                    String mNarration = pBCJRTransaction.getMNarration();
                    Intrinsics.checkNotNull(mNarration);
                    if (StringsKt.contains$default((CharSequence) mNarration, (CharSequence) CJRConstants.ADDED, false, 2, (Object) null)) {
                        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context), CJRConstants.ADD_MONEY_URL, null, 2, null).oZ7qYn(), this.cOkM2, null, 2, null);
                        return;
                    }
                }
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context), CJRConstants.REFUND_MONEY_URL, null, 2, null).oZ7qYn(), this.cOkM2, null, 2, null);
                return;
            }
            if (mTxnType == null || !StringsKt.equals(mTxnType, "DR", true)) {
                return;
            }
            if (StringsKt.equals(pBCJRTransaction.getMType(), "22", true) && pBCJRTransaction.getMNarration() != null) {
                String mNarration2 = pBCJRTransaction.getMNarration();
                Intrinsics.checkNotNull(mNarration2);
                String string = context.getResources().getString(KOcix7AQ.wallet_passbook_auth);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                if (StringsKt.contains$default((CharSequence) mNarration2, (CharSequence) string, false, 2, (Object) null)) {
                    this.cOkM2.setImageResource(VxC6IxVA.wallet_pass_ic_on_hold_txn);
                    return;
                }
            }
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context), CJRConstants.SENT_MONEY_URL, null, 2, null).oZ7qYn(), this.cOkM2, null, 2, null);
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
                    Button button = (Button) dialog.findViewById(IN53Wicu.dialog_returntobank_positive_action);
                    final YgGxq7 ygGxq7 = this.gzG2nSGx;
                    button.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.TJnNTrT
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            YgGxq7.AAnYcst.m7KrVcu(buttonWithTag, this, ygGxq7, i11, dialog, view);
                        }
                    });
                    ((TextView) dialog.findViewById(IN53Wicu.dialog_returntobank_negative_action)).setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.XvzKl
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            YgGxq7.AAnYcst.eTQUrp(dialog, view);
                        }
                    });
                    dialog.show();
                }
            } catch (Exception unused) {
            }
        }

        public final void egsKh(final PBCJRTransaction pBCJRTransaction, final Context context) {
            this.ytgMq.setVisibility(8);
            this.ca3iT.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, GOEop.white));
            this.lw3QOa.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.GlDZha1l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    YgGxq7.AAnYcst.d3penA(pBCJRTransaction, context, view);
                }
            });
            if (Intrinsics.areEqual(pBCJRTransaction.getMTxnType(), "DR") && Intrinsics.areEqual(pBCJRTransaction.getMTxnType(), "22")) {
                String mNarration = pBCJRTransaction.getMNarration();
                Intrinsics.checkNotNull(mNarration);
                String string = context.getString(KOcix7AQ.wallet_passbook_auth);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                if (StringsKt.contains$default((CharSequence) mNarration, (CharSequence) string, false, 2, (Object) null)) {
                    this.lw3QOa.setVisibility(0);
                    this.lw3QOa.setText(context.getResources().getString(KOcix7AQ.wallet_passbook_on_hold_txn_text));
                    this.ca3iT.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, GOEop.wallet_color_fafbfb));
                    this.xnFvJEz.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, GOEop.color_b8c2cb));
                    this.ytgMq.setVisibility(0);
                    this.xnFvJEz.setText(Html.fromHtml("₹<b>" + pBCJRTransaction.getMTxnAmount() + "</b>", 63));
                    return;
                }
            }
            this.lw3QOa.setVisibility(8);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x00b5 A[EDGE_INSN: B:15:0x00b5->B:16:0x00b7 BREAK  A[LOOP:0: B:8:0x0032->B:14:0x00b2]] */
        public final void f4bPf(PBCJRTransaction pBCJRTransaction, Context context, boolean z10) {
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
                    Intrinsics.checkNotNull(extendedTxnInfo4);
                    if (iMTWLV == Integer.parseInt(extendedTxnInfo4.getSubWalletType())) {
                        ArrayList<ExtendedTxnInfo> extendedTxnInfo5 = pBCJRTransaction.getExtendedTxnInfo();
                        Intrinsics.checkNotNull(extendedTxnInfo5);
                        ExtendedTxnInfo extendedTxnInfo6 = extendedTxnInfo5.get(i10);
                        Intrinsics.checkNotNull(extendedTxnInfo6);
                        if (!TextUtils.isEmpty(extendedTxnInfo6.getClosingBalance())) {
                            ArrayList<ExtendedTxnInfo> extendedTxnInfo7 = pBCJRTransaction.getExtendedTxnInfo();
                            Intrinsics.checkNotNull(extendedTxnInfo7);
                            ExtendedTxnInfo extendedTxnInfo8 = extendedTxnInfo7.get(i10);
                            Intrinsics.checkNotNull(extendedTxnInfo8);
                            DecimalFormat decimalFormat = new DecimalFormat(F2eIDhA8.aXYSYCVY(Double.parseDouble(extendedTxnInfo8.getClosingBalance())), DecimalFormatSymbols.getInstance(Locale.ENGLISH));
                            ArrayList<ExtendedTxnInfo> extendedTxnInfo9 = pBCJRTransaction.getExtendedTxnInfo();
                            Intrinsics.checkNotNull(extendedTxnInfo9);
                            ExtendedTxnInfo extendedTxnInfo10 = extendedTxnInfo9.get(i10);
                            Intrinsics.checkNotNull(extendedTxnInfo10);
                            str = decimalFormat.format(Double.parseDouble(extendedTxnInfo10.getClosingBalance()));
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

        public final void fIz14cTt(String str, JSONObject jSONObject, PBCJRTransaction pBCJRTransaction) {
            AZpXlk8 aZpXlk8 = AZpXlk8.eszJ2B0a;
            Context applicationContext = PassbookHelper.getImplListener().getApplicationContext();
            Intrinsics.checkNotNull(applicationContext);
            if (TextUtils.isEmpty(aZpXlk8.zDWsfFRp(applicationContext, "sso_token=", "", true))) {
                return;
            }
            IPassbookListener implListener = PassbookHelper.getImplListener();
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            implListener.getWalletTokenFromJarvis((Activity) context, new N1vNRFSd(str, jSONObject), PBCommonNetworkCall.VerticalId.PB_WALLET);
        }

        public final void fk0tr(PBPGTokenList pBPGTokenList, String str, JSONObject jSONObject) {
            String pgToken = PassbookHelper.getImplListener().getPgToken(pBPGTokenList);
            p497q7.Lx1jI.cSLNcU("PVN", "walletSSOToken :: " + pgToken);
            if (TextUtils.isEmpty(pgToken)) {
                return;
            }
            if (pgToken == null) {
                pgToken = "";
            }
            sVizei(str, jSONObject, pgToken);
        }

        public final SwipeRevealLayoutPassbook gOqrBax() {
            return this.qLTwSRg;
        }

        public final void jNLC3lHE(PBCJRTransaction pBCJRTransaction) {
            Intrinsics.checkNotNullParameter(pBCJRTransaction, "<set-?>");
            this.kEFka3 = pBCJRTransaction;
        }

        public final void kOOHmYh(PBCJRTransaction pBCJRTransaction, Context context) {
            pBCJRTransaction.getMTxnAmount();
            double amount = 0.0d;
            if (pBCJRTransaction.getExtendedTxnInfo() != null) {
                ArrayList<ExtendedTxnInfo> extendedTxnInfo = pBCJRTransaction.getExtendedTxnInfo();
                Intrinsics.checkNotNull(extendedTxnInfo);
                if (extendedTxnInfo.size() > 0) {
                    ArrayList<ExtendedTxnInfo> extendedTxnInfo2 = pBCJRTransaction.getExtendedTxnInfo();
                    Intrinsics.checkNotNull(extendedTxnInfo2);
                    int size = extendedTxnInfo2.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        int iMTWLV = this.gzG2nSGx.mTWLV();
                        ArrayList<ExtendedTxnInfo> extendedTxnInfo3 = pBCJRTransaction.getExtendedTxnInfo();
                        Intrinsics.checkNotNull(extendedTxnInfo3);
                        ExtendedTxnInfo extendedTxnInfo4 = extendedTxnInfo3.get(i10);
                        Intrinsics.checkNotNull(extendedTxnInfo4);
                        String subWalletType = extendedTxnInfo4.getSubWalletType();
                        Intrinsics.checkNotNullExpressionValue(subWalletType, "getSubWalletType(...)");
                        if (iMTWLV == Integer.parseInt(subWalletType)) {
                            ArrayList<ExtendedTxnInfo> extendedTxnInfo5 = pBCJRTransaction.getExtendedTxnInfo();
                            Intrinsics.checkNotNull(extendedTxnInfo5);
                            ExtendedTxnInfo extendedTxnInfo6 = extendedTxnInfo5.get(i10);
                            Intrinsics.checkNotNull(extendedTxnInfo6);
                            amount += extendedTxnInfo6.getAmount();
                        }
                    }
                }
            }
            String strSubstring = new DecimalFormat(this.nhkrxQ, DecimalFormatSymbols.getInstance(Locale.ENGLISH)).format(Double.parseDouble(String.valueOf(amount)));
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

        /* JADX WARN: Code duplicated, block: B:20:0x0089 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:21:0x008b  */
        /* JADX WARN: Code duplicated, block: B:22:0x0090  */
        /* JADX WARN: Code duplicated, block: B:38:0x00cc  */
        /* JADX WARN: Code duplicated, block: B:40:0x00d2 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:41:0x00d4  */
        /* JADX WARN: Code duplicated, block: B:45:0x00df  */
        /* JADX WARN: Code duplicated, block: B:47:0x00e5  */
        /* JADX WARN: Code duplicated, block: B:53:0x00f2  */
        /* JADX WARN: Code duplicated, block: B:66:0x00f5 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:68:0x00f5 A[SYNTHETIC] */
        public final void mK94T(int i10, PBCJRTransaction pBCJRTransaction, Context context) {
            int size;
            String buttonName;
            String actionUrl;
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
                    if (!StringsKt.endsWith$default(lowerCase, "refundtopg", false, 2, (Object) null) || XrElQq.rtsRj.puVo4fuE(context)) {
                        if (cJRButton != null) {
                            actionUrl = cJRButton.getActionUrl();
                        } else {
                            actionUrl = null;
                        }
                        if (actionUrl != null && StringsKt.equals(pBCJRTransaction.getMType(), "1", true) && StringsKt.equals(pBCJRTransaction.getMLabel(), "UTS", true)) {
                            this.vskcqLTQ.setVisibility(0);
                            LinearLayout linearLayout = this.vskcqLTQ;
                            if (cJRButton == null || (buttonName2 = cJRButton.getButtonName()) == null) {
                                buttonName2 = "";
                            }
                            String mWalletOrderId = pBCJRTransaction.getMWalletOrderId();
                            linearLayout.addView(n84TFkA9(buttonName2, mWalletOrderId != null ? mWalletOrderId : "", context));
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
                new AJaMBK(context, this, arrayList, this.pz7TsV, iQTUhfZ, i10, pBCJRTransaction, "", true);
            } else {
                this.pz7TsV.setVisibility(8);
            }
        }

        public final Button n84TFkA9(String str, final String str2, final Context context) {
            Button button = new Button(context);
            button.setText(str);
            button.setTag(str);
            button.setTextColor(context.getResources().getColor(GOEop.paytm_blue));
            button.setTextSize(2, 13.0f);
            button.setPadding(8, 0, 8, 0);
            button.setBackgroundColor(0);
            button.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, GOEop.wallet_color_blue_passbook_action));
            button.setTypeface(p497q7.D4KLUvX.eszJ2B0a(context, "Roboto-Medium.ttf"));
            button.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.UME36
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    YgGxq7.AAnYcst.wtGiK9b(context, this, str2, view);
                }
            });
            return button;
        }

        public final void oqgjooY() {
            this.dNE3s.setVisibility(8);
        }

        public final boolean rrOpSI(PBCJRTransaction pBCJRTransaction) {
            String tag;
            PBCJRTransaction.MY3jR tagInfo = pBCJRTransaction.getTagInfo();
            if (tagInfo == null || (tag = tagInfo.getTag()) == null) {
                return false;
            }
            return !TextUtils.isEmpty(tag);
        }

        public final String sMxPLer(Context context, PBCJRTransaction pBCJRTransaction) {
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

        public final void sVizei(String url, JSONObject jSONObject, String walletSsoToken) {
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
            if (URLUtil.isValidUrl(strIvfTYNl) && p497q7.Lx1jI.eGN7m5(this.itemView.getContext())) {
                HTkVBZ3.eszJ2B0a(this.itemView.getContext()).aXYSYCVY(new MwFCYRl(strIvfTYNl, new HQRREN() { // from class: com.paytmbank.walletnew.PFxq9EI
                    @Override // com.paytmbank.walletnew.HQRREN
                    public final void onResponse(Object obj) {
                        YgGxq7.AAnYcst.myMyVU(this.njNibPNp, (PBNetworkDataModel) obj);
                    }
                }, new LNd998w(), new ANa7XE(), null, map, string, PBCommonNetworkCall.MethodType.POST, PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.SILENT, YgGxq7.class.getName()));
            }
        }

        public final void wZvYQ(PBCJRTransaction pBCJRTransaction, Context context, boolean z10) {
            String mTxnType = pBCJRTransaction.getMTxnType();
            if (pBCJRTransaction.getMTxnStatus() != null && StringsKt.equals(pBCJRTransaction.getMTxnStatus(), "SUCCESS", true)) {
                if (StringsKt.equals(mTxnType, "all", true) && StringsKt.equals(pBCJRTransaction.getMTxnType(), "DR", true) && StringsKt.equals(pBCJRTransaction.getMType(), "22", true)) {
                    String mNarration = pBCJRTransaction.getMNarration();
                    Intrinsics.checkNotNull(mNarration);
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

        public final HQRREN yiLiUsMh(final Context context) {
            return new HQRREN() { // from class: com.paytmbank.walletnew.Dd4ako
                @Override // com.paytmbank.walletnew.HQRREN
                public final void onResponse(Object obj) {
                    YgGxq7.AAnYcst.nyeBEo(context, (PBNetworkDataModel) obj);
                }
            };
        }

        public final void z3luKc(final PBCJRTransaction transaction, final int i10) {
            String tag;
            Intrinsics.checkNotNullParameter(transaction, "transaction");
            Context context = this.itemView.getContext();
            jNLC3lHE(transaction);
            if (this.gzG2nSGx.zYD7SXW6 == null) {
                this.gzG2nSGx.zYD7SXW6 = Boolean.valueOf(NaInibRC.rjljd6i().rJCQt16());
            }
            TextView textView = this.gmzPK;
            Intrinsics.checkNotNull(context);
            textView.setText(sMxPLer(context, transaction));
            this.zYD7SXW6.setText(transaction.getFormattedTxnTime());
            this.xINpNt2d.setText("");
            this.fdmP9GD.setVisibility(8);
            Intrinsics.checkNotNull(context);
            kOOHmYh(transaction, context);
            Intrinsics.checkNotNull(context);
            ceTXybVl(transaction, context, i10);
            Intrinsics.checkNotNull(context);
            Boolean bool = this.gzG2nSGx.zYD7SXW6;
            Intrinsics.checkNotNull(bool);
            f4bPf(transaction, context, bool.booleanValue());
            Intrinsics.checkNotNull(context);
            Boolean bool2 = this.gzG2nSGx.zYD7SXW6;
            Intrinsics.checkNotNull(bool2);
            wZvYQ(transaction, context, bool2.booleanValue());
            Intrinsics.checkNotNull(context);
            egsKh(transaction, context);
            Intrinsics.checkNotNull(context);
            mK94T(i10, transaction, context);
            this.vskcqLTQ.setVisibility(8);
            this.pz7TsV.setVisibility(0);
            RelativeLayout relativeLayout = this.ca3iT;
            final YgGxq7 ygGxq7 = this.gzG2nSGx;
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.SM1HI9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    YgGxq7.AAnYcst.ydGaB1bU(ygGxq7, i10, transaction, view);
                }
            });
            this.dNE3s.setVisibility(0);
            if (rrOpSI(transaction)) {
                this.njNibPNp.setText(context.getString(KOcix7AQ.wallet_passbook_edit_tag));
            } else {
                this.njNibPNp.setText(context.getString(KOcix7AQ.wallet_passbook_tag_this_payment));
            }
            this.i2VlO.setVisibility(8);
            PBCJRTransaction.MY3jR tagInfo = transaction.getTagInfo();
            if (tagInfo == null || (tag = tagInfo.getTag()) == null || TextUtils.isEmpty(tag)) {
                return;
            }
            this.i2VlO.setVisibility(0);
            this.i2VlO.setText(tag);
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
                p497q7.AXWzg4r.jAM6dcNA(context, context.getString(KOcix7AQ.wallet_passbook_error), this.njNibPNp.getString(KOcix7AQ.wallet_passbook_some_went_wrong), new q7.AXWzg4r.U080F() { // from class: com.paytmbank.walletnew.Oep9LPTI
                    @Override // q7.AXWzg4r.U080F
                    public final void onDialogDismissed() {
                        YgGxq7.AAnYcst.RFQ3AA8.aXYSYCVY();
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void aXYSYCVY() {
            }
        }

        public static final void eImdmIyv() {
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w implements SKLHgO6 {
            @Override // com.paytmbank.walletnew.SKLHgO6
            public void onErrorResponse(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            }
        }
    }
}
