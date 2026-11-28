package com.paytmbank.walletnew;

import android.animation.Animator;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.paytmbank.walletnew.passbook.beans.PBCJRTransaction;
import com.paytmbank.walletnew.passbook.search.PassbookSearchActivity;
import com.paytmbank.walletnew.passbook.subWallet.IJRAddMoneyHelperListener;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.math.BigDecimal;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class KVttp extends W8ZYB implements Kuh1mAB7, CJRConstants, RecyclerView.O5Z56VT6, View.OnClickListener, IJRAddMoneyHelperListener {
    public int bBHqyf;
    public int ca3iT;
    public TextView dNE3s;
    public TextView fdmP9GD;
    public LinearLayout gmzPK;
    public ImageView i2VlO;
    public SwipeRefreshLayout kEFka3;
    public ArrayList lw3QOa;
    public RecyclerView njNibPNp;
    public TextView pz7TsV;
    public W7Cnq5 sRtu3PUY;
    public LinearLayoutManager vo5p9AUA;
    public TextView vskcqLTQ;
    public androidx.core.view.O5Z56VT6 xINpNt2d;
    public FragmentActivity ytgMq;
    public String zYD7SXW6;
    public int zigsCJW;
    public boolean xnFvJEz = false;
    public boolean cOkM2 = false;
    public boolean qLTwSRg = false;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements View.OnTouchListener {
        public AAnYcst() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class GU39Hcg extends GestureDetector.SimpleOnGestureListener {
        public GU39Hcg() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            KVttp kVttp = KVttp.this;
            kVttp.xnFvJEz = true;
            RecyclerView recyclerView = kVttp.njNibPNp;
            if (recyclerView == null) {
                return;
            }
            View viewFindChildViewUnder = recyclerView.findChildViewUnder(motionEvent.getX(), motionEvent.getY());
            KVttp.this.oBgel(KVttp.this.njNibPNp.getChildPosition(viewFindChildViewUnder), viewFindChildViewUnder);
            super.onLongPress(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            KVttp kVttp = KVttp.this;
            RecyclerView recyclerView = kVttp.njNibPNp;
            if (recyclerView == null || kVttp.sRtu3PUY == null) {
                return false;
            }
            View viewFindChildViewUnder = recyclerView.findChildViewUnder(motionEvent.getX(), motionEvent.getY());
            int childPosition = KVttp.this.njNibPNp.getChildPosition(viewFindChildViewUnder);
            KVttp kVttp2 = KVttp.this;
            W7Cnq5 w7Cnq5 = kVttp2.sRtu3PUY;
            if (w7Cnq5 == null) {
                kVttp2.sRtu3PUY = kVttp2.new W7Cnq5(viewFindChildViewUnder, childPosition);
            } else {
                w7Cnq5.aXYSYCVY(viewFindChildViewUnder);
                KVttp.this.sRtu3PUY.eszJ2B0a(childPosition);
            }
            KVttp.this.oXxpXY(viewFindChildViewUnder, childPosition);
            return super.onSingleTapConfirmed(motionEvent);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w extends RecyclerView.AXWzg4r {
        public LNd998w() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
        public void onScrollStateChanged(RecyclerView recyclerView, int i10) {
            super.onScrollStateChanged(recyclerView, i10);
            if (i10 != 0) {
                return;
            }
            KVttp kVttp = KVttp.this;
            if (kVttp.vo5p9AUA == null) {
                return;
            }
            kVttp.lF33E();
            KVttp kVttp2 = KVttp.this;
            kVttp2.zigsCJW = kVttp2.vo5p9AUA.getChildCount();
            KVttp kVttp3 = KVttp.this;
            kVttp3.ca3iT = kVttp3.vo5p9AUA.getItemCount();
            KVttp kVttp4 = KVttp.this;
            kVttp4.bBHqyf = kVttp4.vo5p9AUA.findFirstVisibleItemPosition();
            FragmentActivity activity = KVttp.this.getActivity();
            BZKpDF bZKpDF = (BZKpDF) activity;
            if (bZKpDF.mWpOmnr5()) {
                return;
            }
            KVttp kVttp5 = KVttp.this;
            int i11 = kVttp5.zigsCJW;
            int i12 = kVttp5.bBHqyf;
            if (i11 + i12 < kVttp5.ca3iT || i12 < 0) {
                return;
            }
            bZKpDF.a(true);
            if (p497q7.Lx1jI.eGN7m5(activity)) {
                fc6oya3h.XbU7b xbU7b = KVttp.this.ytgMq;
                if (xbU7b == null || !((BZKpDF) xbU7b).qLLw0g()) {
                    bZKpDF.vjNfR5j();
                } else {
                    bZKpDF.f4bPf();
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
        public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            super.onScrolled(recyclerView, i10, i11);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements SwipeRefreshLayout.JQAVH {
        public MY3jR() {
        }

        @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.JQAVH
        public void gOqrBax() {
            KVttp kVttp = KVttp.this;
            kVttp.qLTwSRg = true;
            kVttp.kEFka3.setRefreshing(false);
            KVttp.this.mEx3H();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements Runnable {
        public RFQ3AA8() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList arrayListBJd1xA;
            KVttp kVttp = KVttp.this;
            if (kVttp.zYD7SXW6 == null || (arrayListBJd1xA = ((BZKpDF) kVttp.getActivity()).bJd1xA(KVttp.this.zYD7SXW6)) == null) {
                return;
            }
            KVttp kVttp2 = KVttp.this;
            if (kVttp2.njNibPNp != null) {
                int size = kVttp2.lw3QOa.size();
                KVttp.this.lw3QOa.addAll(arrayListBJd1xA);
                if (size == 0) {
                    KVttp.this.lF33E();
                }
                ((AYbzSm) KVttp.this.njNibPNp.getAdapter()).sgXstV(arrayListBJd1xA);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 {
        public int aXYSYCVY;
        public View eszJ2B0a;

        public W7Cnq5(View view, int i10) {
            this.eszJ2B0a = view;
            this.aXYSYCVY = i10;
        }

        public void aXYSYCVY(View view) {
            this.eszJ2B0a = view;
        }

        public void eszJ2B0a(int i10) {
            this.aXYSYCVY = i10;
        }
    }

    public final void a(View view) {
        AccelerateInterpolator accelerateInterpolator = new AccelerateInterpolator();
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        viewPropertyAnimatorAnimate.translationY(view.getHeight()).setDuration(500L).setInterpolator(accelerateInterpolator).setListener(new XbU7b(view, viewPropertyAnimatorAnimate)).start();
    }

    public final void b(View view) {
        AccelerateInterpolator accelerateInterpolator = new AccelerateInterpolator();
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        viewPropertyAnimatorAnimate.translationY(0).setDuration(500L).setInterpolator(accelerateInterpolator).setListener(new N1vNRFSd(viewPropertyAnimatorAnimate)).start();
    }

    public final void c(View view) {
        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) view.findViewById(IN53Wicu.swipeRefreshLayout);
        this.kEFka3 = swipeRefreshLayout;
        swipeRefreshLayout.setEnabled(false);
        this.njNibPNp = (RecyclerView) view.findViewById(IN53Wicu.passbook_entrylist_recycler);
        this.dNE3s = (TextView) view.findViewById(IN53Wicu.passbook_entrylist_no_result_layout_no_data_tv);
        this.i2VlO = (ImageView) view.findViewById(IN53Wicu.passbook_entrylist_no_result_layout_no_data_img);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        this.vo5p9AUA = linearLayoutManager;
        this.njNibPNp.setLayoutManager(linearLayoutManager);
        this.njNibPNp.setItemAnimator(new androidx.recyclerview.widget.HicDZW());
        AYbzSm aYbzSm = new AYbzSm(this, this.lw3QOa, this.zYD7SXW6);
        this.njNibPNp.setAdapter(aYbzSm);
        this.njNibPNp.setPadding(0, 0, 0, 0);
        FragmentActivity activity = getActivity();
        this.ytgMq = activity;
        if (!(activity instanceof BZKpDF) || activity.isFinishing() || ((BZKpDF) this.ytgMq).qLLw0g()) {
            k1LND7E1();
        } else {
            k1LND7E1();
            d(view);
            fc6oya3h.XbU7b xbU7b = this.ytgMq;
            if (xbU7b != null && ((BZKpDF) xbU7b).bJd1xA(this.zYD7SXW6) != null) {
                ArrayList arrayListBJd1xA = ((BZKpDF) this.ytgMq).bJd1xA(this.zYD7SXW6);
                if (arrayListBJd1xA == null) {
                    arrayListBJd1xA = new ArrayList();
                }
                if (arrayListBJd1xA.size() > 0) {
                    int size = this.lw3QOa.size();
                    this.lw3QOa.addAll(arrayListBJd1xA);
                    if (size == 0) {
                        lF33E();
                    }
                }
                aYbzSm.sgXstV(arrayListBJd1xA);
                aYbzSm.yiLiUsMh(0);
            }
        }
        this.kEFka3.setOnRefreshListener(new MY3jR());
        this.njNibPNp.addOnItemTouchListener(this);
        this.xINpNt2d = new androidx.core.view.O5Z56VT6(getActivity(), new GU39Hcg());
    }

    public final void catQJwg() {
        this.njNibPNp = null;
        this.vo5p9AUA = null;
        this.zYD7SXW6 = null;
        this.gmzPK = null;
        this.xINpNt2d = null;
        System.gc();
    }

    public final void d(View view) {
        LinearLayout linearLayout = (LinearLayout) view.findViewById(IN53Wicu.passbook_entry_bottombar_parent_rl);
        this.gmzPK = linearLayout;
        ImageView imageView = (ImageView) linearLayout.findViewById(IN53Wicu.passbook_entry_bottombar_cross_iv);
        this.vskcqLTQ = (TextView) this.gmzPK.findViewById(IN53Wicu.passbook_entry_bottombar_received_value_tv);
        this.fdmP9GD = (TextView) this.gmzPK.findViewById(IN53Wicu.passbook_entry_bottombar_paid_value_tv);
        this.pz7TsV = (TextView) this.gmzPK.findViewById(IN53Wicu.passbook_entry_bottombar_net_value_tv);
        imageView.setOnClickListener(this);
        this.gmzPK.setOnTouchListener(new AAnYcst());
    }

    public final void dxmdhl6(int i10, View view) {
        AYbzSm aYbzSm = (AYbzSm) this.njNibPNp.getAdapter();
        if (view == null || aYbzSm == null) {
            return;
        }
        aYbzSm.oyaOvpOs(i10, view);
    }

    public final boolean ekiPo() {
        LinearLayout linearLayout;
        if (this.gmzPK == null || ((AYbzSm) this.njNibPNp.getAdapter()) == null || (linearLayout = this.gmzPK) == null || linearLayout.getVisibility() != 0 || getActivity().isFinishing()) {
            return false;
        }
        a(this.gmzPK);
        return true;
    }

    public boolean fNlKEW8() {
        return this.cOkM2;
    }

    @Override // com.paytmbank.walletnew.Kuh1mAB7
    public boolean idA9qq() {
        return ekiPo() && fNlKEW8();
    }

    public final void k1LND7E1() {
        this.njNibPNp.addOnScrollListener(new LNd998w());
    }

    public void lF33E() {
        fc6oya3h.XbU7b activity;
        LinearLayoutManager linearLayoutManager;
        if (!this.cOkM2 || (activity = getActivity()) == null || this.njNibPNp == null || (linearLayoutManager = this.vo5p9AUA) == null) {
            return;
        }
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        RecyclerView.GU39Hcg adapter = this.njNibPNp.getAdapter();
        if (adapter == null || adapter.getItemCount() <= 0) {
            ((BZKpDF) activity).c("");
            return;
        }
        BZKpDF bZKpDF = (BZKpDF) activity;
        bZKpDF.c(bZKpDF.osx7Pl0E("yyyy-MM-dd HH:mm:ss", "MMMM yyyy", iFindFirstVisibleItemPosition >= 0 ? ((AYbzSm) adapter).q1ORKN(iFindFirstVisibleItemPosition).getMTxnDate() : ((PBCJRTransaction) this.lw3QOa.get(0)).getMTxnDate()));
        ((AYbzSm) adapter).yiLiUsMh(iFindFirstVisibleItemPosition);
    }

    public void mEx3H() {
        if (getActivity() instanceof BZKpDF) {
            ((BZKpDF) getActivity()).n();
        } else {
            getActivity();
        }
    }

    public final void oBgel(int i10, View view) {
        AYbzSm aYbzSm = (AYbzSm) this.njNibPNp.getAdapter();
        if (aYbzSm == null || view == null || this.gmzPK == null || this.vskcqLTQ == null || this.fdmP9GD == null || this.pz7TsV == null) {
            return;
        }
        aYbzSm.gOqrBax(i10, view);
        int iDhljW = aYbzSm.dhljW();
        float[] fArrHtsFy = aYbzSm.htsFy();
        if (iDhljW <= 0 || this.gmzPK.getVisibility() != 8) {
            float f10 = fArrHtsFy[0];
            float f11 = fArrHtsFy[1];
            if (f10 == f11) {
                float f12 = fArrHtsFy[2];
                if (f11 == f12 && f12 == 0.0f) {
                    a(this.gmzPK);
                }
            }
        } else {
            this.gmzPK.setVisibility(0);
            b(this.gmzPK);
        }
        Resources resources = getResources();
        int i11 = KOcix7AQ.wallet_passbook_wallet_rs;
        this.vskcqLTQ.setText(String.format(resources.getString(i11), wPmIc(fArrHtsFy[0], 2) + ""));
        this.fdmP9GD.setText(String.format(getResources().getString(i11), wPmIc(fArrHtsFy[1], 2) + ""));
        if (fArrHtsFy[2] >= 0.0f) {
            this.pz7TsV.setText(getResources().getString(KOcix7AQ.wallet_passbook_wallet_rs_sign) + wPmIc(fArrHtsFy[2], 2));
            return;
        }
        this.pz7TsV.setText(Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + getResources().getString(KOcix7AQ.wallet_passbook_wallet_rs_sign) + Math.abs(wPmIc(fArrHtsFy[2], 2)));
    }

    public final void oXxpXY(View view, int i10) {
        if (!this.xnFvJEz || ((BZKpDF) this.ytgMq).qLLw0g()) {
            dxmdhl6(i10, view);
        } else {
            oBgel(i10, view);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
    }

    @Override // com.paytmbank.walletnew.passbook.subWallet.IJRAddMoneyHelperListener
    public void onAddMoneyInvalidAmountEntered(String str) {
        if (TextUtils.isEmpty(str) || !isAdded()) {
            return;
        }
        fc6oya3h.XbU7b activity = getActivity();
        if (activity instanceof BZKpDF) {
            ((BZKpDF) activity).uYRSwDm(8);
        }
        p497q7.Lx1jI.vX83xAS8(getActivity(), getString(KOcix7AQ.wallet_passbook_error), str);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        fc6oya3h.XbU7b activity = getActivity();
        if (activity == null || !(activity instanceof BZKpDF)) {
            return;
        }
        ((BZKpDF) activity).kD6QDVn(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == IN53Wicu.passbook_entry_bottombar_cross_iv) {
            ekiPo();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.zYD7SXW6 = getArguments().getString(CJRConstants.PASSBOOK_ENTRY_TYPE, "all");
        View viewInflate = layoutInflater.inflate(UpCEL.wallet_pass_fragment_passbook_entry, (ViewGroup) null);
        this.lw3QOa = new ArrayList();
        c(viewInflate);
        this.sRtu3PUY = new W7Cnq5(null, 0);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        SwipeRefreshLayout swipeRefreshLayout = this.kEFka3;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.removeAllViews();
            this.kEFka3.setEnabled(false);
        }
        fc6oya3h.XbU7b activity = getActivity();
        if (activity != null && (activity instanceof BZKpDF)) {
            ((BZKpDF) activity).smw6jwGK(this);
        }
        catQJwg();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.O5Z56VT6
    public boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        androidx.core.view.O5Z56VT6 o5z56vt6 = this.xINpNt2d;
        if (o5z56vt6 == null) {
            return false;
        }
        o5z56vt6.eszJ2B0a(motionEvent);
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void setMenuVisibility(boolean z10) {
        super.setMenuVisibility(z10);
        this.cOkM2 = z10;
        if (z10) {
            try {
                lF33E();
            } catch (Exception unused) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void tGEOvI2(boolean z10, String str) {
        if (z10) {
            try {
                TextView textView = this.dNE3s;
                if (textView != null && this.i2VlO != null) {
                    boolean z11 = false;
                    textView.setVisibility(0);
                    this.i2VlO.setVisibility(0);
                    FragmentActivity activity = getActivity();
                    if (activity instanceof BZKpDF) {
                        if (((BZKpDF) activity).qLLw0g()) {
                            if (activity == 0 || activity.isFinishing()) {
                                return;
                            }
                            if (activity instanceof PassbookSearchActivity) {
                                this.dNE3s.setText(getResources().getString(KOcix7AQ.wallet_passbook_no_search_result));
                                this.i2VlO.setImageResource(VxC6IxVA.wallet_pass_no_entry_passbook);
                                return;
                            } else {
                                this.dNE3s.setText(getResources().getString(KOcix7AQ.wallet_passbook_no_result_transfer_tobank));
                                this.i2VlO.setImageResource(VxC6IxVA.wallet_pass_no_entry_passbook);
                                return;
                            }
                        }
                        ArrayList arrayListBJd1xA = ((BZKpDF) activity).bJd1xA("all");
                        if (arrayListBJd1xA != null && arrayListBJd1xA.size() > 0) {
                            z11 = true;
                        }
                        if (!TextUtils.isEmpty(str) && str.equalsIgnoreCase("all")) {
                            this.dNE3s.setText(getResources().getString(KOcix7AQ.wallet_passbook_no_transaction_result_all));
                            this.i2VlO.setImageResource(VxC6IxVA.wallet_pass_no_entry_passbook);
                            return;
                        }
                        if (!TextUtils.isEmpty(str) && str.equalsIgnoreCase("DR")) {
                            if (z11) {
                                this.dNE3s.setText(getResources().getString(KOcix7AQ.wallet_passbook_no_transaction_result_more_paid));
                            } else {
                                this.dNE3s.setText(getResources().getString(KOcix7AQ.wallet_passbook_no_transaction_result_paid));
                            }
                            this.i2VlO.setImageResource(VxC6IxVA.wallet_pass_no_recent_payment);
                            return;
                        }
                        if (!TextUtils.isEmpty(str) && str.equalsIgnoreCase(CJRConstants.CREDIT_ADDED)) {
                            if (z11) {
                                this.dNE3s.setText(getResources().getString(KOcix7AQ.wallet_passbook_no_transaction_result_more_added));
                            } else {
                                this.dNE3s.setText(getResources().getString(KOcix7AQ.wallet_passbook_no_transaction_result_added));
                            }
                            this.i2VlO.setImageResource(VxC6IxVA.wallet_pass_add_money_no_data);
                            return;
                        }
                        if (TextUtils.isEmpty(str) || !str.equalsIgnoreCase("CR")) {
                            return;
                        }
                        if (z11) {
                            this.dNE3s.setText(getResources().getString(KOcix7AQ.wallet_passbook_no_transaction_result_more_received));
                        } else {
                            this.dNE3s.setText(getResources().getString(KOcix7AQ.wallet_passbook_no_transaction_result_received));
                        }
                        this.i2VlO.setImageResource(VxC6IxVA.wallet_pass_no_requests_icon);
                        return;
                    }
                    return;
                }
            } catch (Exception unused) {
                return;
            } catch (OutOfMemoryError unused2) {
                System.gc();
                return;
            }
        }
        TextView textView2 = this.dNE3s;
        if (textView2 == null || this.i2VlO == null) {
            return;
        }
        textView2.setVisibility(8);
        this.i2VlO.setVisibility(8);
    }

    @Override // com.paytmbank.walletnew.Kuh1mAB7
    public void v() {
        if (getActivity() == null || isDetached()) {
            return;
        }
        if (getActivity() == null || !getActivity().isFinishing()) {
            SwipeRefreshLayout swipeRefreshLayout = this.kEFka3;
            if (swipeRefreshLayout != null) {
                swipeRefreshLayout.setRefreshing(false);
            }
            getActivity().runOnUiThread(new RFQ3AA8());
        }
    }

    public float wPmIc(float f10, int i10) {
        return new BigDecimal(Float.toString(f10)).setScale(i10, 4).floatValue();
    }

    public void zECWbFJ(String str, JSONObject jSONObject, PBCJRTransaction pBCJRTransaction) {
        if (getActivity() instanceof BZKpDF) {
            ((BZKpDF) getActivity()).f6F84m(str, jSONObject, pBCJRTransaction);
        }
    }

    public void zQo6G(String str) {
        if (getActivity() instanceof BZKpDF) {
            ((BZKpDF) getActivity()).b(str);
        }
    }

    @Override // com.paytmbank.walletnew.passbook.subWallet.IJRAddMoneyHelperListener
    public void onAddMoneyRequestComplete() {
    }

    @Override // com.paytmbank.walletnew.passbook.subWallet.IJRAddMoneyHelperListener
    public void onAddMoneyRequestStart() {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements Animator.AnimatorListener {
        public final /* synthetic */ ViewPropertyAnimator eszJ2B0a;

        public N1vNRFSd(ViewPropertyAnimator viewPropertyAnimator) {
            this.eszJ2B0a = viewPropertyAnimator;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.eszJ2B0a.setListener(null);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b implements Animator.AnimatorListener {
        public final /* synthetic */ ViewPropertyAnimator aXYSYCVY;
        public final /* synthetic */ View eszJ2B0a;

        public XbU7b(View view, ViewPropertyAnimator viewPropertyAnimator) {
            this.eszJ2B0a = view;
            this.aXYSYCVY = viewPropertyAnimator;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.aXYSYCVY.setListener(null);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            AYbzSm aYbzSm = (AYbzSm) KVttp.this.njNibPNp.getAdapter();
            View view = this.eszJ2B0a;
            if (view != null) {
                view.setVisibility(8);
            }
            if (aYbzSm != null) {
                aYbzSm.rtsRj();
            }
            KVttp.this.xnFvJEz = false;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    @Override // com.paytmbank.walletnew.passbook.subWallet.IJRAddMoneyHelperListener
    public void onAddMoneyVerifyResponse(String str) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.O5Z56VT6
    public void onRequestDisallowInterceptTouchEvent(boolean z10) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.O5Z56VT6
    public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
