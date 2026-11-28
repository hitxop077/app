package com.paytmbank.walletnew;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class BCEZ1ax extends RecyclerView.GU39Hcg {
    public final MPwmFsf njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends RecyclerView.GMtmhHQ {
        public TextView fdmP9GD;
        public TextView gmzPK;
        public AppCompatImageView njNibPNp;
        public View pz7TsV;
        public TextView vo5p9AUA;
        public TextView vskcqLTQ;
        public TextView xINpNt2d;
        public TextView zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.njNibPNp = (AppCompatImageView) itemView.findViewById(IN53Wicu.toll_vehicle_icons_bg_iv);
            this.vo5p9AUA = (TextView) itemView.findViewById(IN53Wicu.toll_entry_heading1);
            this.gmzPK = (TextView) itemView.findViewById(IN53Wicu.toll_entry_text1);
            this.zYD7SXW6 = (TextView) itemView.findViewById(IN53Wicu.toll_entry_text2);
            this.xINpNt2d = (TextView) itemView.findViewById(IN53Wicu.toll_entry_text3);
            this.fdmP9GD = (TextView) itemView.findViewById(IN53Wicu.toll_amount_tv);
            this.vskcqLTQ = (TextView) itemView.findViewById(IN53Wicu.toll_txn_status);
            this.pz7TsV = itemView.findViewById(IN53Wicu.passagehistory_row);
        }

        public final TextView bsO5Vo() {
            return this.vo5p9AUA;
        }

        public final View c1pvtY() {
            return this.pz7TsV;
        }

        public final TextView eImdmIyv() {
            return this.zYD7SXW6;
        }

        public final TextView eTQUrp() {
            return this.gmzPK;
        }

        public final TextView mK94T() {
            return this.xINpNt2d;
        }

        public final TextView n84TFkA9() {
            return this.fdmP9GD;
        }

        public final TextView nyeBEo() {
            return this.vskcqLTQ;
        }

        public final AppCompatImageView sMxPLer() {
            return this.njNibPNp;
        }
    }

    public BCEZ1ax(MPwmFsf mTollPresenter) {
        Intrinsics.checkNotNullParameter(mTollPresenter, "mTollPresenter");
        this.njNibPNp = mTollPresenter;
    }

    public static final void uTIfLNK0(BCEZ1ax bCEZ1ax, int i10, View view) {
        bCEZ1ax.qLLw0g(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.njNibPNp.dUI84();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: jAM6dcNA, reason: merged with bridge method [inline-methods] */
    public MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(UpCEL.wallet_pass_toll_passbook_entry_row, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new MY3jR(viewInflate);
    }

    public final String mTWLV(String str) {
        return this.njNibPNp.eLbhX59K(str);
    }

    public final void q1ORKN(MY3jR mY3jR, final int i10) {
        String plazaName;
        String txnStatus;
        if (i10 < 0 || i10 >= this.njNibPNp.dUI84()) {
            return;
        }
        HpuKe hpuKeQLLw0g = this.njNibPNp.qLLw0g(i10);
        String txnAmount = hpuKeQLLw0g != null ? hpuKeQLLw0g.getTxnAmount() : null;
        Intrinsics.checkNotNull(txnAmount);
        String txnTypeApp = hpuKeQLLw0g != null ? hpuKeQLLw0g.getTxnTypeApp() : null;
        Intrinsics.checkNotNull(txnTypeApp);
        String strZPJpxWz = zPJpxWz(txnAmount, txnTypeApp);
        String readerTS = hpuKeQLLw0g != null ? hpuKeQLLw0g.getReaderTS() : null;
        Intrinsics.checkNotNull(readerTS);
        String strRjljd6i = rjljd6i(readerTS);
        String strRjljd6i2 = this.njNibPNp.rjljd6i(hpuKeQLLw0g.getVehicleRegNo());
        int iZPJpxWz = this.njNibPNp.zPJpxWz(hpuKeQLLw0g.getTxnTypeApp());
        if (!TextUtils.isEmpty(hpuKeQLLw0g.getPlazaName())) {
            plazaName = hpuKeQLLw0g.getPlazaName();
        } else if (TextUtils.isEmpty(hpuKeQLLw0g.getPlazaId())) {
            plazaName = this.njNibPNp.uTIfLNK0();
        } else {
            String plazaId = hpuKeQLLw0g.getPlazaId();
            Intrinsics.checkNotNull(plazaId);
            plazaName = mTWLV(plazaId);
        }
        mY3jR.bsO5Vo().setText(hpuKeQLLw0g.getNarration());
        mY3jR.mK94T().setText(strRjljd6i);
        if (iZPJpxWz != 0) {
            mY3jR.eTQUrp().setCompoundDrawablesWithIntrinsicBounds(iZPJpxWz, 0, 0, 0);
        }
        mY3jR.eTQUrp().setText(plazaName);
        if (URLUtil.isValidUrl(hpuKeQLLw0g.getQ7.SFMiYa.KEY_CONTACT_IMAGEURL java.lang.String())) {
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR2 = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context context = mY3jR.sMxPLer().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRPv6OM = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR2.eszJ2B0a(context), hpuKeQLLw0g.getQ7.SFMiYa.KEY_CONTACT_IMAGEURL java.lang.String(), null, 2, null).pv6OM(this.njNibPNp.eszJ2B0a(50), this.njNibPNp.eszJ2B0a(50));
            int i11 = VxC6IxVA.wallet_pass_car;
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRPv6OM.aB0u11(Integer.valueOf(i11)).zPJpxWz(Integer.valueOf(i11)), mY3jR.sMxPLer(), null, 2, null);
        } else {
            mY3jR.sMxPLer().setImageBitmap(this.njNibPNp.aXYSYCVY());
        }
        mY3jR.n84TFkA9().setText(strZPJpxWz);
        mY3jR.eImdmIyv().setText(strRjljd6i2);
        if (StringsKt.equals("NON_FIN", hpuKeQLLw0g.getTxnTypeApp(), true)) {
            txnStatus = hpuKeQLLw0g.getTxnTypeDesc();
        } else {
            txnStatus = StringsKt.equals("PENDING", hpuKeQLLw0g.getTxnStatus(), true) ? hpuKeQLLw0g.getTxnStatus() : "";
        }
        mY3jR.nyeBEo().setText(txnStatus);
        mY3jR.c1pvtY().setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.KWmkxbj
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BCEZ1ax.uTIfLNK0(this.njNibPNp, i10, view);
            }
        });
    }

    public final void qLLw0g(int i10) {
        this.njNibPNp.yxejkub(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: rJCQt16, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(MY3jR holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        q1ORKN(holder, i10);
    }

    public final String rjljd6i(String str) {
        return this.njNibPNp.uYRSwDm(str);
    }

    public final String zPJpxWz(String str, String str2) {
        return this.njNibPNp.zDWsfFRp(str, str2);
    }
}
