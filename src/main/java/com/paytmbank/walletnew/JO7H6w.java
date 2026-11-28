package com.paytmbank.walletnew;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.walletnew.passbook.statementDownload.activity.StatementDownloadActivity;
import com.paytmbank.walletnew.passbook.subWallet.PassbookSubwalletActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class JO7H6w extends W8ZYB implements Pajtr {
    public Activity bBHqyf;
    public LottieAnimationView ca3iT;
    public int dNE3s = 0;
    public BCEZ1ax fdmP9GD;
    public RecyclerView gmzPK;
    public RelativeLayout i2VlO;
    public TextView njNibPNp;
    public RelativeLayout pz7TsV;
    public View vo5p9AUA;
    public LinearLayoutManager vskcqLTQ;
    public HIlq5 xINpNt2d;
    public NestedScrollView xnFvJEz;
    public MPwmFsf zYD7SXW6;
    public LinearLayout zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements DialogInterface.OnClickListener {
        public final /* synthetic */ GMtmhHQ njNibPNp;

        public AAnYcst(GMtmhHQ gMtmhHQ) {
            this.njNibPNp = gMtmhHQ;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.cancel();
            if (p497q7.Lx1jI.eGN7m5(JO7H6w.this.getActivity())) {
                HTkVBZ3.eszJ2B0a(JO7H6w.this.getActivity()).aXYSYCVY(this.njNibPNp);
            } else {
                JO7H6w.this.x2wCHV(this.njNibPNp);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Intent intent = new Intent(JO7H6w.this.getActivity(), (Class<?>) StatementDownloadActivity.class);
            intent.putExtra("CallingFragment", StatementDownloadActivity.TRANSACTION_TOLL_PASSAGE_HISTORY_FRAGMENT);
            JO7H6w.this.startActivity(intent);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements NestedScrollView.N1vNRFSd {
        public RFQ3AA8() {
        }

        @Override // androidx.core.widget.NestedScrollView.N1vNRFSd
        public void eszJ2B0a(NestedScrollView nestedScrollView, int i10, int i11, int i12, int i13) {
            if (i11 == nestedScrollView.getChildAt(0).getMeasuredHeight() - nestedScrollView.getMeasuredHeight()) {
                if (JO7H6w.this.zYD7SXW6.mTWLV()) {
                    JO7H6w.this.zYD7SXW6.rJCQt16();
                } else {
                    JO7H6w.this.zYD7SXW6.rtsRj();
                }
            }
        }
    }

    private void ekiPo() {
        this.xnFvJEz.setOnScrollChangeListener(new RFQ3AA8());
    }

    @Override // com.paytmbank.walletnew.Pajtr
    public void a() {
        this.zigsCJW.setVisibility(0);
        IXjeG.eszJ2B0a.eLbhX59K(this.ca3iT);
    }

    @Override // com.paytmbank.walletnew.Pajtr
    public void b() {
        this.zigsCJW.setVisibility(8);
        IXjeG.eszJ2B0a.ivfTYNl(this.ca3iT);
    }

    @Override // com.paytmbank.walletnew.Pajtr
    public void f(String str) {
        this.njNibPNp.setText(str);
        this.i2VlO.setVisibility(0);
    }

    @Override // com.paytmbank.walletnew.Pajtr
    public void htsFy(int i10, int i11) {
        if (i10 == 0 && i11 > 0) {
            this.zYD7SXW6.oZ7qYn(0);
        }
        if (i10 == 0 && i11 == 0) {
            this.i2VlO.setVisibility(8);
        }
        if (i10 == 0 && i11 == 0) {
            this.vo5p9AUA.setVisibility(0);
        } else {
            this.vo5p9AUA.setVisibility(8);
        }
        if (i10 == 0) {
            this.fdmP9GD.notifyDataSetChanged();
        } else {
            this.fdmP9GD.notifyItemRangeChanged(i10, i11);
        }
    }

    public void initViews(View view) {
        int i10 = IN53Wicu.toll_date_heading;
        this.i2VlO = (RelativeLayout) view.findViewById(i10);
        this.njNibPNp = (TextView) view.findViewById(i10).findViewById(IN53Wicu.passbook_entry_row_heading_month_tv);
        this.zigsCJW = (LinearLayout) view.findViewById(IN53Wicu.loader_ll);
        this.ca3iT = (LottieAnimationView) view.findViewById(IN53Wicu.wallet_loader);
        int i11 = IN53Wicu.noresult_toll_passagehistory;
        this.pz7TsV = (RelativeLayout) view.findViewById(i11);
        this.gmzPK = (RecyclerView) view.findViewById(IN53Wicu.toll_passbook_recycler);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        this.vskcqLTQ = linearLayoutManager;
        this.gmzPK.setLayoutManager(linearLayoutManager);
        this.gmzPK.setItemAnimator(new androidx.recyclerview.widget.HicDZW());
        BCEZ1ax bCEZ1ax = new BCEZ1ax(this.zYD7SXW6);
        this.fdmP9GD = bCEZ1ax;
        this.gmzPK.setAdapter(bCEZ1ax);
        this.vo5p9AUA = view.findViewById(i11);
        this.xnFvJEz = (NestedScrollView) view.findViewById(IN53Wicu.nsv_wallet);
        ekiPo();
        view.findViewById(i10).setOnClickListener(new MY3jR());
        MPwmFsf mPwmFsf = this.zYD7SXW6;
        if (mPwmFsf == null || !mPwmFsf.jAM6dcNA()) {
            return;
        }
        this.zYD7SXW6.rJCQt16();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 3 && i11 == -1) {
            ekiPo();
        }
        if (i10 == 1234) {
            ekiPo();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(UpCEL.wallet_pass_fragment_toll, (ViewGroup) null);
        this.xINpNt2d = new HIlq5(getActivity());
        this.bBHqyf = getActivity();
        this.zYD7SXW6 = new MPwmFsf(this.xINpNt2d, this, this.bBHqyf);
        initViews(viewInflate);
        return viewInflate;
    }

    @Override // com.paytmbank.walletnew.Pajtr
    public void x2wCHV(GMtmhHQ gMtmhHQ) {
        try {
            FragmentActivity activity = getActivity();
            if (activity != null && !activity.isFinishing()) {
                androidx.appcompat.app.AAnYcst.MY3jR mY3jR = new androidx.appcompat.app.AAnYcst.MY3jR(activity);
                mY3jR.setTitle(getResources().getString(KOcix7AQ.wallet_passbook_no_connection));
                mY3jR.osx7Pl0E(getResources().getString(KOcix7AQ.wallet_passbook_no_internet));
                mY3jR.qLLw0g(getResources().getString(KOcix7AQ.wallet_passbook_network_retry_yes), new AAnYcst(gMtmhHQ));
                mY3jR.uYRSwDm();
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.paytmbank.walletnew.Pajtr
    public void xtDvlagA(String str, String str2) {
        if (getActivity() == null || getActivity().isFinishing()) {
            return;
        }
        p497q7.Lx1jI.vX83xAS8(getActivity(), str, str2);
    }

    @Override // com.paytmbank.walletnew.Pajtr
    public void yFlnvGrD(Throwable th2) {
        FragmentActivity activity;
        if ((th2 instanceof PBNetworkCustomError) && (activity = getActivity()) != null && isAdded() && !activity.isFinishing()) {
            LiQxZ8.eszJ2B0a.eLbhX59K(getActivity(), th2, PassbookSubwalletActivity.class.getName());
        }
    }

    @Override // com.paytmbank.walletnew.Pajtr
    public void qOG2riO() {
    }
}
