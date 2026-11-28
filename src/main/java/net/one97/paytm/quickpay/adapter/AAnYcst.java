package net.one97.paytm.quickpay.adapter;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.utility.imagelib.VVpVRy;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import net.one97.paytm.R;
import net.one97.paytm.auth.activity.AJRAuthActivity;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.quick_pay.StandingInstructionList;
import net.one97.paytm.common.entity.quick_pay.SupportingData;
import net.one97.paytm.common.entity.recharge.CJRBillDetails;
import net.one97.paytm.common.entity.recharge.CJRFrequentOrder;
import net.one97.paytm.quickpay.activity.PaymentReminderCreationActivity;
import net.one97.paytm.quickpay.utilities.SwipeRevealLayout;
import net.one97.paytm.recharge.common.utils.AL02fFI;
import net.one97.paytm.recharge.common.utils.Qq2TyU2J;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class AAnYcst extends RecyclerView.GU39Hcg {
    public ArrayList dNE3s;
    public XbU7b gmzPK;
    public List njNibPNp;
    public N1vNRFSd pz7TsV;
    public Context vo5p9AUA;
    public final net.one97.paytm.quickpay.utilities.MY3jR vskcqLTQ;
    public ArrayList zYD7SXW6 = new MY3jR();
    public final int xINpNt2d = 1;
    public final int fdmP9GD = 2;

    /* JADX INFO: renamed from: net.one97.paytm.quickpay.adapter.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class RunnableC1946AAnYcst implements Runnable {

        /* JADX INFO: renamed from: net.one97.paytm.quickpay.adapter.AAnYcst$AAnYcst$MY3jR */
        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Runnable {
            public MY3jR() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (!p497q7.LNd998w.iQPti(AAnYcst.this.vo5p9AUA)) {
                    AAnYcst.this.d3penA(PaymentReminderCreationActivity.class.getName(), true, AAnYcst.this.vo5p9AUA.getString(R.string.hello_sign_in), null, false);
                    return;
                }
                Intent intent = new Intent(AAnYcst.this.vo5p9AUA, (Class<?>) PaymentReminderCreationActivity.class);
                intent.setFlags(536870912);
                AAnYcst.this.vo5p9AUA.startActivity(intent);
            }
        }

        public RunnableC1946AAnYcst() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ((Activity) AAnYcst.this.vo5p9AUA).runOnUiThread(new MY3jR());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class GU39Hcg extends RecyclerView.GMtmhHQ implements View.OnClickListener {
        public TextView bBHqyf;
        public TextView cOkM2;
        public TextView ca3iT;
        public TextView dNE3s;
        public TextView fdmP9GD;
        public RelativeLayout gmzPK;
        public TextView i2VlO;
        public LinearLayout kEFka3;
        public ImageView lw3QOa;
        public LinearLayout nhkrxQ;
        public RelativeLayout njNibPNp;
        public TextView pz7TsV;
        public SwipeRevealLayout qLTwSRg;
        public ImageView sRtu3PUY;
        public RelativeLayout vo5p9AUA;
        public TextView vskcqLTQ;
        public TextView xINpNt2d;
        public TextView xnFvJEz;
        public ImageView ytgMq;
        public TextView zYD7SXW6;
        public TextView zigsCJW;

        /* JADX INFO: renamed from: net.one97.paytm.quickpay.adapter.AAnYcst$GU39Hcg$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class ViewOnClickListenerC1947AAnYcst implements View.OnClickListener {
            public final /* synthetic */ CJRFrequentOrder njNibPNp;

            public ViewOnClickListenerC1947AAnYcst(CJRFrequentOrder cJRFrequentOrder) {
                this.njNibPNp = cJRFrequentOrder;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AL02fFI.d3penA(this.njNibPNp, AAnYcst.this.vo5p9AUA);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements View.OnClickListener {
            public final /* synthetic */ CJRFrequentOrder njNibPNp;

            public MY3jR(CJRFrequentOrder cJRFrequentOrder) {
                this.njNibPNp = cJRFrequentOrder;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (AAnYcst.this.pz7TsV != null) {
                    AAnYcst.this.pz7TsV.ksKCnVS(this.njNibPNp, GU39Hcg.this.getAdapterPosition(), (String) GU39Hcg.this.gmzPK.getTag());
                }
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class RFQ3AA8 implements View.OnClickListener {
            public final /* synthetic */ StandingInstructionList njNibPNp;

            public RFQ3AA8(StandingInstructionList standingInstructionList) {
                this.njNibPNp = standingInstructionList;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (this.njNibPNp.isMarkedAsPaid()) {
                    AAnYcst.this.gmzPK.tV9jQB5(GU39Hcg.this.getAdapterPosition());
                } else {
                    AAnYcst.this.wtGiK9b(this.njNibPNp);
                }
            }
        }

        public GU39Hcg(View view) {
            super(view);
            this.njNibPNp = (RelativeLayout) view.findViewById(R.id.qp_initial_name_rl);
            this.zYD7SXW6 = (TextView) view.findViewById(R.id.qp_initial_name_tv);
            this.xINpNt2d = (TextView) view.findViewById(R.id.tvPrimaryIdentifier);
            this.fdmP9GD = (TextView) view.findViewById(R.id.tvSecondaryIdentifier);
            this.vskcqLTQ = (TextView) view.findViewById(R.id.tvDueDate);
            this.pz7TsV = (TextView) view.findViewById(R.id.tvAmount);
            this.sRtu3PUY = (ImageView) view.findViewById(R.id.p2p_profile_iv);
            this.dNE3s = (TextView) view.findViewById(R.id.last_paid_txt);
            this.qLTwSRg = (SwipeRevealLayout) view.findViewById(R.id.swipe_layout_2);
            this.vo5p9AUA = (RelativeLayout) view.findViewById(R.id.rl_qp_container);
            this.i2VlO = (TextView) view.findViewById(R.id.more_qp_tv);
            this.zigsCJW = (TextView) view.findViewById(R.id.delete_tv);
            this.vo5p9AUA.setOnClickListener(this);
            view.findViewById(R.id.delete_tv).setOnClickListener(this);
            view.findViewById(R.id.more_qp_tv).setOnClickListener(this);
            this.ca3iT = (TextView) view.findViewById(R.id.qp_reminder_tv);
            TextView textView = (TextView) view.findViewById(R.id.mark_as_paid_txt);
            this.bBHqyf = textView;
            textView.setOnClickListener(this);
            this.gmzPK = (RelativeLayout) view.findViewById(R.id.mark_as_paid_lyt);
            this.xnFvJEz = (TextView) view.findViewById(R.id.mark_as_paid_view);
            this.kEFka3 = (LinearLayout) view.findViewById(R.id.ll_due_date);
            this.ytgMq = (ImageView) view.findViewById(R.id.paid_icon);
            this.nhkrxQ = (LinearLayout) view.findViewById(R.id.ll_pay_container);
            this.lw3QOa = (ImageView) view.findViewById(R.id.img_qp_tick);
            this.cOkM2 = (TextView) view.findViewById(R.id.recent_automatic_tv);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int id2 = view.getId();
            if (id2 == R.id.rl_qp_container) {
                AAnYcst.this.gmzPK.onItemClick(view, getAdapterPosition());
                return;
            }
            if (id2 == R.id.more_qp_tv) {
                AAnYcst.this.gmzPK.pIeOLUO0(getAdapterPosition());
                return;
            }
            if (id2 == R.id.delete_tv) {
                AAnYcst.this.vskcqLTQ.ivfTYNl(getAdapterPosition() + "");
                AAnYcst.this.gmzPK.kwniG(getAdapterPosition());
                return;
            }
            if (id2 == R.id.mark_as_paid_txt) {
                AAnYcst.this.gmzPK.tV9jQB5(getAdapterPosition());
                return;
            }
            if (id2 == R.id.recent_automatic_tv) {
                if (this.itemView.getContext().getString(R.string.recent_action_setup_automatic).equalsIgnoreCase(this.cOkM2.getText().toString())) {
                    if (view.getTag() != null) {
                        AAnYcst.this.gmzPK.yRhi0ouT((CJRFrequentOrder) view.getTag());
                    }
                } else {
                    if (!this.itemView.getContext().getString(R.string.recent_action_manage_automatic).equalsIgnoreCase(this.cOkM2.getText().toString()) || view.getTag() == null) {
                        return;
                    }
                    AAnYcst.this.gmzPK.eeGvX4e((CJRFrequentOrder) view.getTag());
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:67:0x02b0 A[Catch: Exception -> 0x0317, TryCatch #3 {Exception -> 0x0317, blocks: (B:65:0x02a6, B:67:0x02b0, B:69:0x02c9, B:73:0x031e, B:75:0x036e, B:76:0x03bb), top: B:183:0x02a6 }] */
        /* JADX WARN: Code duplicated, block: B:69:0x02c9 A[Catch: Exception -> 0x0317, TryCatch #3 {Exception -> 0x0317, blocks: (B:65:0x02a6, B:67:0x02b0, B:69:0x02c9, B:73:0x031e, B:75:0x036e, B:76:0x03bb), top: B:183:0x02a6 }] */
        /* JADX WARN: Code duplicated, block: B:72:0x031c A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:73:0x031e A[Catch: Exception -> 0x0317, TryCatch #3 {Exception -> 0x0317, blocks: (B:65:0x02a6, B:67:0x02b0, B:69:0x02c9, B:73:0x031e, B:75:0x036e, B:76:0x03bb), top: B:183:0x02a6 }] */
        /* JADX WARN: Code duplicated, block: B:74:0x036c A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:75:0x036e A[Catch: Exception -> 0x0317, TryCatch #3 {Exception -> 0x0317, blocks: (B:65:0x02a6, B:67:0x02b0, B:69:0x02c9, B:73:0x031e, B:75:0x036e, B:76:0x03bb), top: B:183:0x02a6 }] */
        /* JADX WARN: Code duplicated, block: B:76:0x03bb A[Catch: Exception -> 0x0317, TRY_LEAVE, TryCatch #3 {Exception -> 0x0317, blocks: (B:65:0x02a6, B:67:0x02b0, B:69:0x02c9, B:73:0x031e, B:75:0x036e, B:76:0x03bb), top: B:183:0x02a6 }] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r12v7, types: [android.view.View, android.widget.RelativeLayout] */
        /* JADX WARN: Type inference failed for: r2v121 */
        /* JADX WARN: Type inference failed for: r2v127 */
        /* JADX WARN: Type inference failed for: r2v133 */
        /* JADX WARN: Type inference failed for: r2v134 */
        /* JADX WARN: Type inference failed for: r2v75, types: [boolean] */
        /* JADX WARN: Type inference failed for: r2v76 */
        /* JADX WARN: Type inference failed for: r2v77, types: [java.lang.Object] */
        public void sMxPLer(IJRDataModel iJRDataModel) {
            String str;
            String operatorLogoURL;
            String operator;
            String string;
            W7Cnq5 w7Cnq5;
            int i10;
            String strEszJ2B0a;
            String tagName;
            String string2;
            String nextReminderDate;
            String string3;
            String str2;
            int daysDiff;
            String str3 = (String) AAnYcst.this.zYD7SXW6.get(getAdapterPosition() % 10);
            try {
                if (iJRDataModel instanceof CJRFrequentOrder) {
                    this.ca3iT.setVisibility(8);
                    this.ytgMq.setVisibility(8);
                    this.lw3QOa.setVisibility(8);
                    CJRFrequentOrder cJRFrequentOrder = (CJRFrequentOrder) iJRDataModel;
                    if (cJRFrequentOrder != null) {
                        if (cJRFrequentOrder.getFrequentOrderProduct() != null && cJRFrequentOrder.getFrequentOrderProduct().isSchedulable()) {
                            if (AAnYcst.this.dNE3s != null && !AAnYcst.this.dNE3s.isEmpty()) {
                                String rechargeNumber = cJRFrequentOrder.getRechargeNumber();
                                if (TextUtils.isEmpty(rechargeNumber) || !AAnYcst.this.dNE3s.contains(rechargeNumber)) {
                                    this.cOkM2.setText(this.itemView.getContext().getString(R.string.recent_action_setup_automatic));
                                } else {
                                    this.cOkM2.setText(this.itemView.getContext().getString(R.string.recent_action_manage_automatic));
                                }
                            }
                            this.cOkM2.setVisibility(0);
                            this.cOkM2.setTag(cJRFrequentOrder);
                            this.cOkM2.setOnClickListener(this);
                        }
                        operatorLogoURL = cJRFrequentOrder.getOperatorLogoURL();
                        String strEszJ2B0a2 = p601tl.GU39Hcg.eszJ2B0a(Qq2TyU2J.eszJ2B0a(AAnYcst.this.vo5p9AUA, cJRFrequentOrder.getConfiguration().get("recharge_number")));
                        if (TextUtils.isEmpty(strEszJ2B0a2)) {
                            strEszJ2B0a2 = cJRFrequentOrder.getConfiguration().get("recharge_number");
                        }
                        str = strEszJ2B0a2;
                        operator = TextUtils.isEmpty(cJRFrequentOrder.getOperatorLabel()) ? cJRFrequentOrder.getOperator() : cJRFrequentOrder.getOperatorLabel();
                        string3 = AAnYcst.this.vo5p9AUA.getString(R.string.pay);
                        try {
                            Date date = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss").parse(cJRFrequentOrder.getPaidOn());
                            Calendar calendar = Calendar.getInstance();
                            calendar.setTime(date);
                            String displayName = calendar.getDisplayName(2, 1, Locale.getDefault());
                            int i11 = calendar.get(1);
                            String str4 = calendar.get(5) + " " + displayName + " " + i11;
                            String string4 = AAnYcst.this.vo5p9AUA.getResources().getString(R.string.last_recharge_on_str, str4);
                            if (cJRFrequentOrder.getPayType().equalsIgnoreCase("postpaid") || cJRFrequentOrder.getPayType().equalsIgnoreCase(SFMiYa.PAYTYPE_FEE_PAYMENT) || cJRFrequentOrder.getPayType().equalsIgnoreCase(SFMiYa.PAYTYPE_NEW_REGISTRATION) || cJRFrequentOrder.getPayType().equalsIgnoreCase("Insurance") || cJRFrequentOrder.getPayType().equalsIgnoreCase(SFMiYa.PAYTYPE_LOAN)) {
                                string4 = AAnYcst.this.vo5p9AUA.getResources().getString(R.string.last_paid_on_str, str4);
                            }
                            if (cJRFrequentOrder.getPayType().equalsIgnoreCase(SFMiYa.PAYTYPE_DONATION)) {
                                string4 = AAnYcst.this.vo5p9AUA.getResources().getString(R.string.last_donated_on_str, str4);
                            }
                            CJRBillDetails cjrBillDetails = cJRFrequentOrder.getCjrBillDetails();
                            if (cjrBillDetails != null) {
                                ?? EqualsIgnoreCase = "postpaid".equalsIgnoreCase(cJRFrequentOrder.getPayType());
                                try {
                                    try {
                                        if (EqualsIgnoreCase != 0) {
                                            string4 = AAnYcst.this.vo5p9AUA.getString(R.string.due_date_holder, Lx1jI.hLnhOuCL(cjrBillDetails.getDueDate(), AAnYcst.this.vo5p9AUA.getString(R.string.automatic_payment_history_due_date_sql_format), AAnYcst.this.vo5p9AUA.getString(R.string.my_payments_display_format)));
                                            String strValueOf = String.valueOf(cjrBillDetails.getAmount());
                                            str2 = AAnYcst.this.vo5p9AUA.getString(R.string.pay) + " ₹ " + Lx1jI.cNOKsX(AL02fFI.n84TFkA9(cjrBillDetails.getAmount()));
                                            EqualsIgnoreCase = strValueOf;
                                        } else {
                                            if ("prepaid".equalsIgnoreCase(cJRFrequentOrder.getPayType())) {
                                                Lx1jI.hLnhOuCL(cjrBillDetails.getExpiry(), AAnYcst.this.vo5p9AUA.getString(R.string.automatic_payment_history_due_date_sql_format), AAnYcst.this.vo5p9AUA.getString(R.string.my_payments_display_format));
                                                string4 = AL02fFI.uTIfLNK0(AAnYcst.this.vo5p9AUA, cjrBillDetails.getLabel(), cjrBillDetails, AL02fFI.LNd998w.PREPAID);
                                                String strValueOf2 = String.valueOf(cjrBillDetails.getAmount());
                                                str2 = AAnYcst.this.vo5p9AUA.getString(R.string.pay) + " ₹ " + Lx1jI.cNOKsX(AL02fFI.n84TFkA9(cjrBillDetails.getAmount()));
                                                EqualsIgnoreCase = strValueOf2;
                                            } else {
                                                EqualsIgnoreCase = "";
                                                str2 = string3;
                                            }
                                            daysDiff = cjrBillDetails.getDaysDiff();
                                            if (cJRFrequentOrder.isFirstLoad()) {
                                                this.gmzPK.setVisibility(0);
                                                cJRFrequentOrder.setMarkAsPaidShown(true);
                                                this.gmzPK.setTag(EqualsIgnoreCase);
                                                this.gmzPK.setOnClickListener(new MY3jR(cJRFrequentOrder));
                                                if (daysDiff == 0) {
                                                    this.ca3iT.setVisibility(0);
                                                    this.ca3iT.setText(AAnYcst.this.vo5p9AUA.getResources().getString(R.string.due_today));
                                                    this.ca3iT.setBackground(AAnYcst.this.vo5p9AUA.getResources().getDrawable(R.drawable.payments_reminder_bg));
                                                    this.itemView.findViewById(R.id.ivReminderIcon).setVisibility(8);
                                                    AAnYcst.this.ceTXybVl(this.vskcqLTQ, null);
                                                    this.kEFka3.setVisibility(8);
                                                } else if (daysDiff == 1) {
                                                    this.ca3iT.setVisibility(0);
                                                    this.ca3iT.setText(AAnYcst.this.vo5p9AUA.getResources().getString(R.string.due_tomorrow));
                                                    this.ca3iT.setBackground(AAnYcst.this.vo5p9AUA.getResources().getDrawable(R.drawable.payments_reminder_bg));
                                                    this.itemView.findViewById(R.id.ivReminderIcon).setVisibility(8);
                                                    AAnYcst.this.ceTXybVl(this.vskcqLTQ, null);
                                                    this.kEFka3.setVisibility(8);
                                                } else if (daysDiff < 0) {
                                                    this.ca3iT.setVisibility(0);
                                                    this.ca3iT.setText(AAnYcst.this.vo5p9AUA.getResources().getString(R.string.over_due));
                                                    this.ca3iT.setBackground(AAnYcst.this.vo5p9AUA.getResources().getDrawable(R.drawable.payments_reminder_due_bg));
                                                    this.itemView.findViewById(R.id.ivReminderIcon).setVisibility(8);
                                                    AAnYcst.this.ceTXybVl(this.vskcqLTQ, null);
                                                    this.kEFka3.setVisibility(8);
                                                } else {
                                                    this.ca3iT.setVisibility(8);
                                                    this.vskcqLTQ.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(AAnYcst.this.vo5p9AUA, R.color.color_21c17a));
                                                    this.itemView.findViewById(R.id.ivReminderIcon).setVisibility(0);
                                                    ((ImageView) this.itemView.findViewById(R.id.ivReminderIcon)).setImageDrawable(AAnYcst.this.vo5p9AUA.getResources().getDrawable(R.drawable.reminder));
                                                    AAnYcst.this.ceTXybVl(this.vskcqLTQ, string4);
                                                }
                                            }
                                            string3 = str2;
                                        }
                                    } catch (Exception unused) {
                                        str2 = null;
                                    }
                                    daysDiff = cjrBillDetails.getDaysDiff();
                                    if (cJRFrequentOrder.isFirstLoad()) {
                                        this.gmzPK.setVisibility(0);
                                        cJRFrequentOrder.setMarkAsPaidShown(true);
                                        this.gmzPK.setTag(EqualsIgnoreCase);
                                        this.gmzPK.setOnClickListener(new MY3jR(cJRFrequentOrder));
                                        if (daysDiff == 0) {
                                            this.ca3iT.setVisibility(0);
                                            this.ca3iT.setText(AAnYcst.this.vo5p9AUA.getResources().getString(R.string.due_today));
                                            this.ca3iT.setBackground(AAnYcst.this.vo5p9AUA.getResources().getDrawable(R.drawable.payments_reminder_bg));
                                            this.itemView.findViewById(R.id.ivReminderIcon).setVisibility(8);
                                            AAnYcst.this.ceTXybVl(this.vskcqLTQ, null);
                                            this.kEFka3.setVisibility(8);
                                        } else if (daysDiff == 1) {
                                            this.ca3iT.setVisibility(0);
                                            this.ca3iT.setText(AAnYcst.this.vo5p9AUA.getResources().getString(R.string.due_tomorrow));
                                            this.ca3iT.setBackground(AAnYcst.this.vo5p9AUA.getResources().getDrawable(R.drawable.payments_reminder_bg));
                                            this.itemView.findViewById(R.id.ivReminderIcon).setVisibility(8);
                                            AAnYcst.this.ceTXybVl(this.vskcqLTQ, null);
                                            this.kEFka3.setVisibility(8);
                                        } else if (daysDiff < 0) {
                                            this.ca3iT.setVisibility(0);
                                            this.ca3iT.setText(AAnYcst.this.vo5p9AUA.getResources().getString(R.string.over_due));
                                            this.ca3iT.setBackground(AAnYcst.this.vo5p9AUA.getResources().getDrawable(R.drawable.payments_reminder_due_bg));
                                            this.itemView.findViewById(R.id.ivReminderIcon).setVisibility(8);
                                            AAnYcst.this.ceTXybVl(this.vskcqLTQ, null);
                                            this.kEFka3.setVisibility(8);
                                        } else {
                                            this.ca3iT.setVisibility(8);
                                            this.vskcqLTQ.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(AAnYcst.this.vo5p9AUA, R.color.color_21c17a));
                                            this.itemView.findViewById(R.id.ivReminderIcon).setVisibility(0);
                                            ((ImageView) this.itemView.findViewById(R.id.ivReminderIcon)).setImageDrawable(AAnYcst.this.vo5p9AUA.getResources().getDrawable(R.drawable.reminder));
                                            AAnYcst.this.ceTXybVl(this.vskcqLTQ, string4);
                                        }
                                    }
                                    string3 = str2;
                                } catch (Exception e10) {
                                    e = e10;
                                    string3 = str2;
                                    e.getMessage();
                                }
                            } else {
                                this.ca3iT.setVisibility(8);
                                this.itemView.findViewById(R.id.ivReminderIcon).setVisibility(8);
                                AAnYcst.this.ceTXybVl(this.vskcqLTQ, string4);
                            }
                        } catch (Exception e11) {
                            e = e11;
                        }
                        this.nhkrxQ.setOnClickListener(new ViewOnClickListenerC1947AAnYcst(cJRFrequentOrder));
                    } else {
                        str = "";
                        operatorLogoURL = str;
                        operator = operatorLogoURL;
                        string3 = operator;
                    }
                    this.dNE3s.setVisibility(8);
                    this.i2VlO.setVisibility(8);
                    if (!cJRFrequentOrder.isFirstLoad()) {
                        if (cJRFrequentOrder.isMarkAsPaidShown()) {
                            this.gmzPK.setVisibility(0);
                            AAnYcst aAnYcst = AAnYcst.this;
                            aAnYcst.z3luKc(false, this.xnFvJEz, aAnYcst.vo5p9AUA, null, null);
                        } else {
                            this.gmzPK.setOnClickListener(null);
                            string3 = AAnYcst.this.vo5p9AUA.getString(R.string.pay);
                            AAnYcst aAnYcst2 = AAnYcst.this;
                            aAnYcst2.z3luKc(true, this.xnFvJEz, aAnYcst2.vo5p9AUA, null, null);
                            this.ca3iT.setVisibility(8);
                            this.itemView.findViewById(R.id.ivReminderIcon).setVisibility(8);
                            AAnYcst.this.ceTXybVl(this.vskcqLTQ, null);
                            this.kEFka3.setVisibility(8);
                        }
                    }
                    AAnYcst.this.ceTXybVl(this.pz7TsV, string3);
                    this.bBHqyf.setVisibility(8);
                } else if (iJRDataModel instanceof StandingInstructionList) {
                    StandingInstructionList standingInstructionList = (StandingInstructionList) iJRDataModel;
                    this.ca3iT.setVisibility(0);
                    this.cOkM2.setVisibility(8);
                    if (standingInstructionList != null) {
                        standingInstructionList.setReminderDisplayName(standingInstructionList.getReminderDisplayName());
                        if (TextUtils.isEmpty(standingInstructionList.getReminderDisplayName())) {
                            strEszJ2B0a = p601tl.GU39Hcg.eszJ2B0a(standingInstructionList.getSupportingData() != null ? standingInstructionList.getSupportingData().getTagName() : "");
                        } else {
                            strEszJ2B0a = p601tl.GU39Hcg.eszJ2B0a(standingInstructionList.getReminderDisplayName());
                        }
                        if (!standingInstructionList.getSupportingData().getTagName().equalsIgnoreCase(standingInstructionList.getReminderDisplayName())) {
                            tagName = standingInstructionList.getSupportingData().getTagName();
                        } else if (!TextUtils.isEmpty(standingInstructionList.getSupportingData().getBeneficiaryAccountNumber())) {
                            tagName = AAnYcst.this.vo5p9AUA.getString(R.string.account_num) + standingInstructionList.getSupportingData().getBeneficiaryAccountNumber();
                        } else if (!TextUtils.isEmpty(standingInstructionList.getSupportingData().getBeneficiaryUpiAddress())) {
                            tagName = AAnYcst.this.vo5p9AUA.getString(R.string.bhim) + standingInstructionList.getSupportingData().getBeneficiaryUpiAddress();
                        } else if (TextUtils.isEmpty(standingInstructionList.getSupportingData().getBeneficiaryMobileNumber())) {
                            tagName = "";
                        } else {
                            tagName = AAnYcst.this.vo5p9AUA.getString(R.string.mobile_number_with_colon) + standingInstructionList.getSupportingData().getBeneficiaryMobileNumber();
                        }
                        if (TextUtils.isEmpty(standingInstructionList.getAmount())) {
                            string2 = AAnYcst.this.vo5p9AUA.getString(R.string.pay);
                        } else {
                            string2 = "Pay ₹" + standingInstructionList.getAmount();
                        }
                        if (TextUtils.isEmpty(standingInstructionList.getNextReminderDate())) {
                            w7Cnq5 = W7Cnq5.NONE;
                            string = null;
                        } else {
                            int iETQUrp = AAnYcst.this.eTQUrp(standingInstructionList.getNextReminderDate(), standingInstructionList.getReminderFrequency());
                            if (iETQUrp == 0) {
                                string = AAnYcst.this.vo5p9AUA.getResources().getString(R.string.due_today);
                                w7Cnq5 = W7Cnq5.DUE;
                            } else if (iETQUrp == 1) {
                                string = AAnYcst.this.vo5p9AUA.getResources().getString(R.string.due_tomorrow);
                                w7Cnq5 = W7Cnq5.DUE_TOMOROW;
                            } else if (iETQUrp == -1) {
                                string = AAnYcst.this.vo5p9AUA.getResources().getString(R.string.over_due);
                                w7Cnq5 = W7Cnq5.OVERDUE;
                            } else {
                                try {
                                    nextReminderDate = new SimpleDateFormat("dd MMM yyyy").format(new SimpleDateFormat("yyyy-MM-dd").parse(standingInstructionList.getNextReminderDate()));
                                } catch (Exception unused2) {
                                    nextReminderDate = null;
                                }
                                Resources resources = AAnYcst.this.vo5p9AUA.getResources();
                                if (TextUtils.isEmpty(nextReminderDate)) {
                                    nextReminderDate = standingInstructionList.getNextReminderDate();
                                }
                                string = resources.getString(R.string.reminder_on_qp, nextReminderDate);
                                w7Cnq5 = W7Cnq5.NONE;
                            }
                        }
                        AAnYcst.this.gA0EO(this.dNE3s, standingInstructionList.getAmount(), standingInstructionList.getLastPaid());
                        AAnYcst.this.ceTXybVl(this.pz7TsV, string2);
                        AAnYcst.this.egsKh(standingInstructionList.isMarkedAsPaid(), this.bBHqyf, AAnYcst.this.vo5p9AUA, this.pz7TsV, string2, standingInstructionList.getEnablePaymentsReminder(), this.nhkrxQ, this.lw3QOa);
                        str = strEszJ2B0a;
                        operator = tagName;
                    } else {
                        this.bBHqyf.setVisibility(8);
                        this.dNE3s.setVisibility(8);
                        str = "";
                        string = str;
                        operator = string;
                        w7Cnq5 = null;
                    }
                    this.pz7TsV.setOnClickListener(new RFQ3AA8(standingInstructionList));
                    if (standingInstructionList.isMarkedAsPaid()) {
                        this.itemView.findViewById(R.id.ivReminderIcon).setVisibility(8);
                        AAnYcst.this.ceTXybVl(this.vskcqLTQ, null);
                        this.ca3iT.setVisibility(8);
                    } else {
                        int iOrdinal = w7Cnq5.ordinal();
                        if (iOrdinal == 0 || iOrdinal == 1) {
                            this.ca3iT.setText(string);
                            this.ca3iT.setBackground(AAnYcst.this.vo5p9AUA.getResources().getDrawable(R.drawable.payments_reminder_bg));
                            this.itemView.findViewById(R.id.ivReminderIcon).setVisibility(8);
                            AAnYcst.this.ceTXybVl(this.vskcqLTQ, null);
                        } else if (iOrdinal == 2) {
                            this.ca3iT.setText(string);
                            this.ca3iT.setBackground(AAnYcst.this.vo5p9AUA.getResources().getDrawable(R.drawable.payments_reminder_due_bg));
                            this.itemView.findViewById(R.id.ivReminderIcon).setVisibility(8);
                            AAnYcst.this.ceTXybVl(this.vskcqLTQ, null);
                        } else if (iOrdinal == 3) {
                            this.vskcqLTQ.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(AAnYcst.this.vo5p9AUA, R.color.color_21c17a));
                            this.itemView.findViewById(R.id.ivReminderIcon).setVisibility(0);
                            this.ca3iT.setVisibility(8);
                            if (TextUtils.isEmpty(string)) {
                                ((ImageView) this.itemView.findViewById(R.id.ivReminderIcon)).setVisibility(8);
                                i10 = R.id.ivReminderIcon;
                            } else {
                                View view = this.itemView;
                                i10 = R.id.ivReminderIcon;
                                ((ImageView) view.findViewById(R.id.ivReminderIcon)).setVisibility(0);
                            }
                            ((ImageView) this.itemView.findViewById(i10)).setImageDrawable(AAnYcst.this.vo5p9AUA.getResources().getDrawable(R.drawable.reminder));
                            AAnYcst.this.ceTXybVl(this.vskcqLTQ, string);
                        }
                    }
                    operatorLogoURL = "";
                } else {
                    str = "";
                    operatorLogoURL = str;
                    operator = operatorLogoURL;
                }
                if (TextUtils.isEmpty(operatorLogoURL)) {
                    String strAXYSYCVY = p601tl.GU39Hcg.aXYSYCVY((TextUtils.isEmpty(str) || TextUtils.isDigitsOnly(str)) ? operator : str);
                    this.sRtu3PUY.setVisibility(8);
                    this.njNibPNp.setVisibility(0);
                    this.zYD7SXW6.setBackgroundColor(Color.parseColor(str3));
                    TextView textView = this.zYD7SXW6;
                    if (TextUtils.isEmpty(strAXYSYCVY)) {
                        strAXYSYCVY = "";
                    }
                    textView.setText(strAXYSYCVY);
                } else {
                    this.sRtu3PUY.setVisibility(0);
                    this.njNibPNp.setVisibility(8);
                    VVpVRy.zPJpxWz(AAnYcst.this.vo5p9AUA).pIeOLUO0(operatorLogoURL).oZ7qYn().aB0u11(AAnYcst.this.vo5p9AUA.getResources().getDrawable(2131234667)).oFBLnx7(this.sRtu3PUY);
                }
                AAnYcst.this.ceTXybVl(this.xINpNt2d, str);
                AAnYcst.this.ceTXybVl(this.fdmP9GD, operator);
            } catch (Exception unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w extends RecyclerView.GMtmhHQ implements View.OnClickListener {
        public CardView njNibPNp;

        public LNd998w(View view) {
            super(view);
            CardView cardView = (CardView) view.findViewById(R.id.addNew);
            this.njNibPNp = cardView;
            cardView.setOnClickListener(this);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AAnYcst.this.nyeBEo();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends ArrayList {
        public MY3jR() {
            add("#2cce86");
            add("#6c7cff");
            add("#ffa400");
            add("#b069ec");
            add("#40cdd8");
            add("#fd5c7f");
            add("#f2c110");
            add("#f36bb4");
            add("#3ab6f4");
            add("#a6b7be");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface N1vNRFSd {
        void ksKCnVS(IJRDataModel iJRDataModel, int i10, String str);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements Runnable {
        public RFQ3AA8() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AAnYcst.this.vskcqLTQ.ivfTYNl("0");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum W7Cnq5 {
        DUE(0),
        DUE_TOMOROW(1),
        OVERDUE(2),
        NONE(3);

        int status;

        W7Cnq5(int i10) {
            this.status = i10;
        }

        public int getStatus() {
            return this.status;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface XbU7b {
        void eeGvX4e(CJRFrequentOrder cJRFrequentOrder);

        void kwniG(int i10);

        void onItemClick(View view, int i10);

        void pIeOLUO0(int i10);

        void tV9jQB5(int i10);

        void yRhi0ouT(CJRFrequentOrder cJRFrequentOrder);
    }

    public AAnYcst(Context context, List list, XbU7b xbU7b, N1vNRFSd n1vNRFSd) {
        net.one97.paytm.quickpay.utilities.MY3jR mY3jR = new net.one97.paytm.quickpay.utilities.MY3jR();
        this.vskcqLTQ = mY3jR;
        this.vo5p9AUA = context;
        this.njNibPNp = list;
        this.gmzPK = xbU7b;
        this.pz7TsV = n1vNRFSd;
        mY3jR.zPJpxWz(true);
    }

    public void c1pvtY(int i10) {
        net.one97.paytm.quickpay.utilities.MY3jR mY3jR = this.vskcqLTQ;
        if (mY3jR != null) {
            mY3jR.ivfTYNl(i10 + "");
        }
    }

    public final void ceTXybVl(TextView textView, String str) {
        if (TextUtils.isEmpty(str)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(str);
        }
    }

    public final void d3penA(String str, boolean z10, String str2, String str3, boolean z11) {
        Intent intent = new Intent(this.vo5p9AUA, (Class<?>) AJRAuthActivity.class);
        if (str != null) {
            intent.putExtra("resultant activity", str);
            p497q7.LNd998w.rCZ0V(RkpDetection.RKP_TAG, str);
        }
        if (z10) {
            intent.putExtra(SFMiYa.EXTRA_INTENT_SIGN_IN_WITH_STEP_2, true);
        }
        if (!TextUtils.isEmpty(str2)) {
            intent.putExtra(SFMiYa.SIGN_IN_TITLE, str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            intent.putExtra(SFMiYa.SIGN_UP_TITLE, str3);
        }
        if (z11) {
            intent.putExtra("launchSignUp", true);
        }
        intent.putExtra("VERTICAL_NAME", "marketplace");
        ((Activity) this.vo5p9AUA).startActivityForResult(intent, 111);
    }

    public void eImdmIyv() {
        if (this.vskcqLTQ == null || getItemCount() <= 0) {
            return;
        }
        this.vskcqLTQ.oZ7qYn("0");
        new Handler().postDelayed(new RFQ3AA8(), 500L);
    }

    public int eTQUrp(String str, String str2) {
        try {
            Date date = new SimpleDateFormat("yyyy-MM-dd").parse(str);
            Calendar calendar = Calendar.getInstance(TimeZone.getDefault());
            calendar.setTime(date);
            Calendar calendar2 = Calendar.getInstance(TimeZone.getDefault());
            calendar2.get(1);
            if (!this.vo5p9AUA.getString(R.string.monthly).equalsIgnoreCase(str2)) {
                return (this.vo5p9AUA.getString(R.string.weekly).equalsIgnoreCase(str2) && calendar.get(7) == calendar2.get(7)) ? 0 : -1;
            }
            if (calendar.get(1) == calendar2.get(1) && calendar.get(2) == calendar2.get(2) + 1 && calendar.get(5) == calendar2.get(5)) {
                return 0;
            }
            if (calendar.get(1) == calendar2.get(1) && calendar.get(2) == calendar2.get(2)) {
                return calendar.get(5) - calendar2.get(5);
            }
            return -1;
        } catch (ParseException e10) {
            e10.getMessage();
            return -1;
        }
    }

    public final void egsKh(boolean z10, TextView textView, Context context, TextView textView2, String str, boolean z11, LinearLayout linearLayout, ImageView imageView) {
        if (z10 && z11) {
            if (textView2 != null) {
                textView2.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.color_21c17a));
                textView2.setText(context.getResources().getString(R.string.qp_paid));
            }
            if (linearLayout != null) {
                linearLayout.setBackground(context.getResources().getDrawable(R.drawable.rectangle_disable_boundary));
            }
            if (textView != null) {
                textView.setVisibility(8);
            }
            if (imageView != null) {
                imageView.setVisibility(0);
                return;
            }
            return;
        }
        if (textView != null) {
            textView.setVisibility(z11 ? 0 : 8);
            textView.setText(context.getResources().getString(R.string.qp_mark_as_paid));
            textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.color_8f969c));
        }
        if (linearLayout != null) {
            linearLayout.setBackground(context.getResources().getDrawable(R.drawable.rectangle_boundary));
        }
        if (textView2 != null) {
            textView2.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.color_00b9f5));
            textView2.setText(str);
        }
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    public void f4bPf(ArrayList arrayList) {
        this.dNE3s = arrayList;
        notifyDataSetChanged();
    }

    public void fk0tr(int i10, boolean z10) {
        if (this.njNibPNp != null) {
            for (int i11 = 0; i11 < this.njNibPNp.size(); i11++) {
                if (i11 == i10 && (this.njNibPNp.get(i11) instanceof StandingInstructionList)) {
                    ((StandingInstructionList) this.njNibPNp.get(i11)).setMarkedAsPaid(z10);
                    break;
                }
            }
        }
        notifyDataSetChanged();
    }

    public final void gA0EO(TextView textView, String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            if (!TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                textView.setVisibility(8);
                return;
            } else {
                textView.setVisibility(0);
                textView.setText(this.vo5p9AUA.getString(R.string.last_paid_bill_qp_single_value, str2));
                return;
            }
        }
        textView.setVisibility(0);
        textView.setText(this.vo5p9AUA.getString(R.string.last_paid_bill_qp, this.vo5p9AUA.getString(R.string.rs_symbol) + " " + str, str2));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        List list = this.njNibPNp;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        return this.njNibPNp.get(i10) != null ? 1 : 2;
    }

    public void jdF33N(List list, int i10) {
        this.njNibPNp = list;
        IJRDataModel iJRDataModel = (IJRDataModel) list.get(i10);
        if (iJRDataModel != null && (iJRDataModel instanceof CJRFrequentOrder)) {
            CJRFrequentOrder cJRFrequentOrder = (CJRFrequentOrder) iJRDataModel;
            cJRFrequentOrder.setMarkAsPaidShown(false);
            cJRFrequentOrder.setFirstLoad(false);
            cJRFrequentOrder.setCjrBillDetails(null);
        }
        notifyDataSetChanged();
    }

    public String mK94T(boolean z10, String str, String str2, String str3, String str4, String str5) {
        if (!z10) {
            String str6 = "paytmmp://cash_wallet?featuretype=money_transfer&pa=" + str + "&pn=" + str2;
            if (TextUtils.isEmpty(str5)) {
                return str6;
            }
            return str6 + "&am=" + str5;
        }
        String str7 = "paytmmp://cash_wallet?featuretype=money_transfer&account=" + str + "&pn=" + str2 + "&ifsc=" + str3;
        if (!TextUtils.isEmpty(str4)) {
            str7 = str7 + "&bank_name=" + str4;
        }
        if (TextUtils.isEmpty(str5)) {
            return str7;
        }
        return str7 + "&am=" + str5;
    }

    public final void nyeBEo() {
        new Handler().postDelayed(new RunnableC1946AAnYcst(), 400L);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ gMtmhHQ, int i10) {
        if (gMtmhHQ instanceof GU39Hcg) {
            GU39Hcg gU39Hcg = (GU39Hcg) gMtmhHQ;
            gU39Hcg.sMxPLer((IJRDataModel) this.njNibPNp.get(i10));
            this.vskcqLTQ.qLLw0g(new String[0]);
            this.vskcqLTQ.zDWsfFRp(gU39Hcg.qLTwSRg, "" + gMtmhHQ.getAdapterPosition());
            gMtmhHQ.setIsRecyclable(false);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return i10 == 1 ? new GU39Hcg(LayoutInflater.from(this.vo5p9AUA).inflate(R.layout.layout_quick_pay_item_row, viewGroup, false)) : new LNd998w(LayoutInflater.from(this.vo5p9AUA).inflate(R.layout.quick_pay_add_layout, viewGroup, false));
    }

    public void updateList(List list) {
        this.njNibPNp = list;
        notifyDataSetChanged();
    }

    public final void wtGiK9b(StandingInstructionList standingInstructionList) {
        SupportingData supportingData = standingInstructionList.getSupportingData();
        String amount = standingInstructionList.getAmount();
        String reminderDisplayName = standingInstructionList.getReminderDisplayName();
        if (supportingData != null) {
            String beneficiaryAccountNumber = supportingData.getBeneficiaryAccountNumber();
            String beneficiaryUpiAddress = supportingData.getBeneficiaryUpiAddress();
            if (!TextUtils.isEmpty(beneficiaryAccountNumber)) {
                String strMK94T = mK94T(true, beneficiaryAccountNumber, supportingData.getBeneficiaryName(), supportingData.getBeneficiaryIfscCode(), supportingData.getBeneficiaryBankName(), amount);
                if (TextUtils.isEmpty(strMK94T)) {
                    return;
                }
                p745yi.MY3jR.aXYSYCVY(this.vo5p9AUA, strMK94T);
                return;
            }
            if (!TextUtils.isEmpty(beneficiaryUpiAddress)) {
                String strMK94T2 = mK94T(false, beneficiaryUpiAddress, supportingData.getBeneficiaryName(), null, null, amount);
                if (TextUtils.isEmpty(strMK94T2)) {
                    return;
                }
                p745yi.MY3jR.aXYSYCVY(this.vo5p9AUA, strMK94T2);
                return;
            }
            String beneficiaryMobileNumber = supportingData.getBeneficiaryMobileNumber();
            Intent intent = new Intent();
            intent.putExtra("PHONE_NUMBER", beneficiaryMobileNumber);
            intent.putExtra("NAME", reminderDisplayName);
            intent.putExtra("ssid", standingInstructionList.getId());
            if (!TextUtils.isEmpty(amount)) {
                intent.putExtra(Ac.RFQ3AA8.GTM_KEY_AMOUNT, amount);
            }
            p601tl.LNd998w.rjljd6i(intent, (Activity) this.vo5p9AUA);
        }
    }

    public final void z3luKc(boolean z10, TextView textView, Context context, TextView textView2, ImageView imageView) {
        if (z10) {
            textView.setText(context.getResources().getString(R.string.qp_paid));
            textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.color_21c17a));
            if (imageView != null) {
                imageView.setVisibility(0);
                return;
            }
            return;
        }
        textView.setText(context.getResources().getString(R.string.qp_mark_as_paid));
        textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.color_8f969c));
        if (textView2 != null) {
            textView2.setBackground(context.getResources().getDrawable(R.drawable.rectangle_boundary));
            textView2.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.color_00b9f5));
        }
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }
}
