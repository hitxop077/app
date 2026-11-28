package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.FgkUs1;
import com.google.android.exoplayer2.Kb9URZ;
import com.google.android.exoplayer2.MHwrO;
import com.google.android.exoplayer2.OhhnIqrf;
import com.google.common.collect.GAJbYy;
import com.google.common.collect.UhFXwfhx;
import com.paytm.sprint.sdk.SprintConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import muq3905x.DrXCNOo9;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class StyledPlayerControlView extends FrameLayout {
    public static final float[] mMP995;
    public final Drawable aunfN;
    public final TextView bBHqyf;
    public final String c7YX1WU9;
    public final AL02fFI cOkM2;
    public RecyclerView cYUiV;
    public final View ca3iT;
    public final TextView dNE3s;
    public boolean dUMDR3;
    public VX4rr e6J7pX;
    public final Drawable egwiL;
    public ImageView fUgw8K;
    public final View fdmP9GD;
    public boolean[] fhDfH;
    public int fuOP47Cb;
    public boolean gCEutX;
    public final Drawable gWHlGdCk;
    public final View gmzPK;
    public final Drawable gzG2nSGx;
    public final float hPPIn;
    public final ImageView i2VlO;
    public final String iAc5tE;
    public MHwrO iKLSkMU1;
    public View iSYsk6K;
    public AAnYcst j22Ow9vN;
    public int jG3Kcwxd;
    public final Drawable jac3rpKK;
    public final Drawable jjhZYMmG;
    public final Runnable kEFka3;
    public final String kTQyJgB;
    public long[] lMYBjm1Z;
    public final FgkUs1.AAnYcst lw3QOa;
    public final String lxTJQA;
    public final String mmRtg;
    public ImageView n9X1Hwmn;
    public final Drawable nhkrxQ;
    public final RFQ3AA8 njNibPNp;
    public View p6iT88D;
    public N1vNRFSd pJRO5;
    public long[] pLwVUFgf;
    public boolean pl7gz;
    public final TextView pz7TsV;
    public boolean qIFPdAS;
    public final FgkUs1.LNd998w qLTwSRg;
    public final String qfNLGfG;
    public int rIHX3;
    public final Drawable rNBr2J6;
    public int rVVCuD;
    public JQAVH rpQQ1bZ;
    public final StringBuilder sRtu3PUY;
    public PopupWindow t6vEnjR;
    public final float tEbMphw;
    public final String tsE7SX;
    public final String unpHX;
    public boolean utI2b6;
    public GU39Hcg v89owQ;
    public final CopyOnWriteArrayList vo5p9AUA;
    public final View vskcqLTQ;
    public ImageView vuQglJb;
    public final String vzUOf;
    public FsJiNjAN w8CBmK;
    public View wF4dOnYr;
    public boolean[] x7Pg0Y;
    public final Drawable xDFeab8G;
    public final View xINpNt2d;
    public long xKNXp;
    public final TextView xnFvJEz;
    public Resources yTL1Gt;
    public final Formatter ytgMq;
    public final View zYD7SXW6;
    public final ImageView zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends Bv3FS {
        public AAnYcst() {
            super();
        }

        public static /* synthetic */ void rJCQt16(AAnYcst aAnYcst, View view) {
            if (StyledPlayerControlView.this.iKLSkMU1 == null) {
                return;
            }
            nr8mxeqi.RkdvoZ rkdvoZBsO5Vo = StyledPlayerControlView.this.iKLSkMU1.bsO5Vo();
            nr8mxeqi.XR9Xco xR9XcoEszJ2B0a = rkdvoZBsO5Vo.lxTJQA.aXYSYCVY().aXYSYCVY(1).eszJ2B0a();
            HashSet hashSet = new HashSet(rkdvoZBsO5Vo.c7YX1WU9);
            hashSet.remove(1);
            ((MHwrO) t3jmd7k.YcaGN.zPJpxWz(StyledPlayerControlView.this.iKLSkMU1)).n84TFkA9(rkdvoZBsO5Vo.eLbhX59K().z3luKc(xR9XcoEszJ2B0a).jdF33N(hashSet).mK94T());
            StyledPlayerControlView.this.v89owQ.qLLw0g(1, StyledPlayerControlView.this.getResources().getString(O5Z56VT6.exo_track_selection_auto));
            StyledPlayerControlView.this.t6vEnjR.dismiss();
        }

        public final boolean jAM6dcNA(nr8mxeqi.XR9Xco xR9Xco) {
            for (int i10 = 0; i10 < this.njNibPNp.size(); i10++) {
                if (xR9Xco.eLbhX59K(((Lx1jI) this.njNibPNp.get(i10)).eszJ2B0a.aXYSYCVY()) != null) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.android.exoplayer2.ui.StyledPlayerControlView.Bv3FS
        public void mTWLV(String str) {
            StyledPlayerControlView.this.v89owQ.qLLw0g(1, str);
        }

        @Override // com.google.android.exoplayer2.ui.StyledPlayerControlView.Bv3FS
        public void q1ORKN(HicDZW hicDZW) {
            hicDZW.njNibPNp.setText(O5Z56VT6.exo_track_selection_auto);
            hicDZW.vo5p9AUA.setVisibility(jAM6dcNA(((MHwrO) t3jmd7k.MY3jR.ivfTYNl(StyledPlayerControlView.this.iKLSkMU1)).bsO5Vo().lxTJQA) ? 4 : 0);
            hicDZW.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.PGzD6265
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    StyledPlayerControlView.AAnYcst.rJCQt16(this.njNibPNp, view);
                }
            });
        }

        public void rtsRj(List list) {
            this.njNibPNp = list;
            nr8mxeqi.RkdvoZ rkdvoZBsO5Vo = ((MHwrO) t3jmd7k.MY3jR.ivfTYNl(StyledPlayerControlView.this.iKLSkMU1)).bsO5Vo();
            if (list.isEmpty()) {
                StyledPlayerControlView.this.v89owQ.qLLw0g(1, StyledPlayerControlView.this.getResources().getString(O5Z56VT6.exo_track_selection_none));
                return;
            }
            if (!jAM6dcNA(rkdvoZBsO5Vo.lxTJQA)) {
                StyledPlayerControlView.this.v89owQ.qLLw0g(1, StyledPlayerControlView.this.getResources().getString(O5Z56VT6.exo_track_selection_auto));
                return;
            }
            for (int i10 = 0; i10 < list.size(); i10++) {
                Lx1jI lx1jI = (Lx1jI) list.get(i10);
                if (lx1jI.eszJ2B0a()) {
                    StyledPlayerControlView.this.v89owQ.qLLw0g(1, lx1jI.eLbhX59K);
                    return;
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public abstract class Bv3FS extends RecyclerView.GU39Hcg {
        public List njNibPNp = new ArrayList();

        public Bv3FS() {
        }

        public static /* synthetic */ void rjljd6i(Bv3FS bv3FS, DrXCNOo9 drXCNOo9, Lx1jI lx1jI, View view) {
            if (StyledPlayerControlView.this.iKLSkMU1 == null) {
                return;
            }
            nr8mxeqi.RkdvoZ rkdvoZBsO5Vo = StyledPlayerControlView.this.iKLSkMU1.bsO5Vo();
            nr8mxeqi.XR9Xco xR9XcoEszJ2B0a = rkdvoZBsO5Vo.lxTJQA.aXYSYCVY().eLbhX59K(new nr8mxeqi.XR9Xco.RFQ3AA8(drXCNOo9, UhFXwfhx.of(Integer.valueOf(lx1jI.aXYSYCVY)))).eszJ2B0a();
            HashSet hashSet = new HashSet(rkdvoZBsO5Vo.c7YX1WU9);
            hashSet.remove(Integer.valueOf(lx1jI.eszJ2B0a.eLbhX59K()));
            ((MHwrO) t3jmd7k.MY3jR.ivfTYNl(StyledPlayerControlView.this.iKLSkMU1)).n84TFkA9(rkdvoZBsO5Vo.eLbhX59K().z3luKc(xR9XcoEszJ2B0a).jdF33N(hashSet).mK94T());
            bv3FS.mTWLV(lx1jI.eLbhX59K);
            StyledPlayerControlView.this.t6vEnjR.dismiss();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemCount() {
            if (this.njNibPNp.isEmpty()) {
                return 0;
            }
            return this.njNibPNp.size() + 1;
        }

        public abstract void mTWLV(String str);

        public abstract void q1ORKN(HicDZW hicDZW);

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(HicDZW hicDZW, int i10) {
            if (StyledPlayerControlView.this.iKLSkMU1 == null) {
                return;
            }
            if (i10 == 0) {
                q1ORKN(hicDZW);
                return;
            }
            final Lx1jI lx1jI = (Lx1jI) this.njNibPNp.get(i10 - 1);
            final DrXCNOo9 drXCNOo9AXYSYCVY = lx1jI.eszJ2B0a.aXYSYCVY();
            boolean z10 = ((MHwrO) t3jmd7k.MY3jR.ivfTYNl(StyledPlayerControlView.this.iKLSkMU1)).bsO5Vo().lxTJQA.eLbhX59K(drXCNOo9AXYSYCVY) != null && lx1jI.eszJ2B0a();
            hicDZW.njNibPNp.setText(lx1jI.eLbhX59K);
            hicDZW.vo5p9AUA.setVisibility(z10 ? 0 : 4);
            hicDZW.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.ZKBAd
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    StyledPlayerControlView.Bv3FS.rjljd6i(this.njNibPNp, drXCNOo9AXYSYCVY, lx1jI, view);
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
        public HicDZW onCreateViewHolder(ViewGroup viewGroup, int i10) {
            return new HicDZW(LayoutInflater.from(StyledPlayerControlView.this.getContext()).inflate(Gyx10a.exo_styled_sub_settings_list_item, viewGroup, false));
        }

        public void zPJpxWz() {
            this.njNibPNp = Collections.EMPTY_LIST;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class GU39Hcg extends RecyclerView.GU39Hcg {
        public final Drawable[] gmzPK;
        public final String[] njNibPNp;
        public final String[] vo5p9AUA;

        public GU39Hcg(String[] strArr, Drawable[] drawableArr) {
            this.njNibPNp = strArr;
            this.vo5p9AUA = new String[strArr.length];
            this.gmzPK = drawableArr;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemCount() {
            return this.njNibPNp.length;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public long getItemId(int i10) {
            return i10;
        }

        public void qLLw0g(int i10, String str) {
            this.vo5p9AUA[i10] = str;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(W7Cnq5 w7Cnq5, int i10) {
            w7Cnq5.njNibPNp.setText(this.njNibPNp[i10]);
            if (this.vo5p9AUA[i10] == null) {
                w7Cnq5.vo5p9AUA.setVisibility(8);
            } else {
                w7Cnq5.vo5p9AUA.setText(this.vo5p9AUA[i10]);
            }
            if (this.gmzPK[i10] == null) {
                w7Cnq5.gmzPK.setVisibility(8);
            } else {
                w7Cnq5.gmzPK.setImageDrawable(this.gmzPK[i10]);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
        public W7Cnq5 onCreateViewHolder(ViewGroup viewGroup, int i10) {
            return StyledPlayerControlView.this.new W7Cnq5(LayoutInflater.from(StyledPlayerControlView.this.getContext()).inflate(Gyx10a.exo_styled_settings_list_item, viewGroup, false));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class HicDZW extends RecyclerView.GMtmhHQ {
        public final TextView njNibPNp;
        public final View vo5p9AUA;

        public HicDZW(View view) {
            super(view);
            if (t3jmd7k.YcaGN.eszJ2B0a < 26) {
                view.setFocusable(true);
            }
            this.njNibPNp = (TextView) view.findViewById(U080F.exo_text);
            this.vo5p9AUA = view.findViewById(U080F.exo_check);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI {
        public final int aXYSYCVY;
        public final String eLbhX59K;
        public final Kb9URZ.MY3jR eszJ2B0a;

        public Lx1jI(Kb9URZ kb9URZ, int i10, int i11, String str) {
            this.eszJ2B0a = (Kb9URZ.MY3jR) kb9URZ.aXYSYCVY().get(i10);
            this.aXYSYCVY = i11;
            this.eLbhX59K = str;
        }

        public boolean eszJ2B0a() {
            return this.eszJ2B0a.ivfTYNl(this.aXYSYCVY);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class N1vNRFSd extends RecyclerView.GU39Hcg {
        public int gmzPK;
        public final String[] njNibPNp;
        public final float[] vo5p9AUA;

        public N1vNRFSd(String[] strArr, float[] fArr) {
            this.njNibPNp = strArr;
            this.vo5p9AUA = fArr;
        }

        public static /* synthetic */ void rjljd6i(N1vNRFSd n1vNRFSd, int i10, View view) {
            if (i10 != n1vNRFSd.gmzPK) {
                StyledPlayerControlView.this.setPlaybackSpeed(n1vNRFSd.vo5p9AUA[i10]);
            }
            StyledPlayerControlView.this.t6vEnjR.dismiss();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemCount() {
            return this.njNibPNp.length;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
        public HicDZW onCreateViewHolder(ViewGroup viewGroup, int i10) {
            return new HicDZW(LayoutInflater.from(StyledPlayerControlView.this.getContext()).inflate(Gyx10a.exo_styled_sub_settings_list_item, viewGroup, false));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(HicDZW hicDZW, final int i10) {
            String[] strArr = this.njNibPNp;
            if (i10 < strArr.length) {
                hicDZW.njNibPNp.setText(strArr[i10]);
            }
            hicDZW.vo5p9AUA.setVisibility(i10 == this.gmzPK ? 0 : 4);
            hicDZW.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.AliKj1I
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    StyledPlayerControlView.N1vNRFSd.rjljd6i(this.njNibPNp, i10, view);
                }
            });
        }

        public void uTIfLNK0(float f10) {
            int i10 = 0;
            float f11 = Float.MAX_VALUE;
            int i11 = 0;
            while (true) {
                float[] fArr = this.vo5p9AUA;
                if (i10 >= fArr.length) {
                    this.gmzPK = i11;
                    return;
                }
                float fAbs = Math.abs(f10 - fArr[i10]);
                if (fAbs < f11) {
                    i11 = i10;
                    f11 = fAbs;
                }
                i10++;
            }
        }

        public String zPJpxWz() {
            return this.njNibPNp[this.gmzPK];
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 implements MHwrO.LNd998w, AL02fFI.MY3jR, View.OnClickListener, PopupWindow.OnDismissListener {
        public RFQ3AA8() {
        }

        @Override // com.google.android.exoplayer2.ui.AL02fFI.MY3jR
        public void bsO5Vo(AL02fFI aL02fFI, long j10) {
            StyledPlayerControlView.this.qIFPdAS = true;
            if (StyledPlayerControlView.this.xnFvJEz != null) {
                StyledPlayerControlView.this.xnFvJEz.setText(t3jmd7k.YcaGN.oqgjooY(StyledPlayerControlView.this.sRtu3PUY, StyledPlayerControlView.this.ytgMq, j10));
            }
            StyledPlayerControlView.this.w8CBmK.m7KrVcu();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MHwrO mHwrO = StyledPlayerControlView.this.iKLSkMU1;
            if (mHwrO == null) {
                return;
            }
            StyledPlayerControlView.this.w8CBmK.rrOpSI();
            if (StyledPlayerControlView.this.zYD7SXW6 == view) {
                mHwrO.yiLiUsMh();
                return;
            }
            if (StyledPlayerControlView.this.gmzPK == view) {
                mHwrO.sgXstV();
                return;
            }
            if (StyledPlayerControlView.this.fdmP9GD == view) {
                if (mHwrO.oZ7qYn() != 4) {
                    mHwrO.egsKh();
                    return;
                }
                return;
            }
            if (StyledPlayerControlView.this.vskcqLTQ == view) {
                mHwrO.cn2fu();
                return;
            }
            if (StyledPlayerControlView.this.xINpNt2d == view) {
                StyledPlayerControlView.this.jNLC3lHE(mHwrO);
                return;
            }
            if (StyledPlayerControlView.this.i2VlO == view) {
                mHwrO.zlPyDfl(t3jmd7k.Qq2TyU2J.eszJ2B0a(mHwrO.fk0tr(), StyledPlayerControlView.this.jG3Kcwxd));
                return;
            }
            if (StyledPlayerControlView.this.zigsCJW == view) {
                mHwrO.c1pvtY(!mHwrO.supclA());
                return;
            }
            if (StyledPlayerControlView.this.iSYsk6K == view) {
                StyledPlayerControlView.this.w8CBmK.m7KrVcu();
                StyledPlayerControlView styledPlayerControlView = StyledPlayerControlView.this;
                styledPlayerControlView.kOOHmYh(styledPlayerControlView.v89owQ);
                return;
            }
            if (StyledPlayerControlView.this.p6iT88D == view) {
                StyledPlayerControlView.this.w8CBmK.m7KrVcu();
                StyledPlayerControlView styledPlayerControlView2 = StyledPlayerControlView.this;
                styledPlayerControlView2.kOOHmYh(styledPlayerControlView2.pJRO5);
            } else if (StyledPlayerControlView.this.wF4dOnYr == view) {
                StyledPlayerControlView.this.w8CBmK.m7KrVcu();
                StyledPlayerControlView styledPlayerControlView3 = StyledPlayerControlView.this;
                styledPlayerControlView3.kOOHmYh(styledPlayerControlView3.j22Ow9vN);
            } else if (StyledPlayerControlView.this.n9X1Hwmn == view) {
                StyledPlayerControlView.this.w8CBmK.m7KrVcu();
                StyledPlayerControlView styledPlayerControlView4 = StyledPlayerControlView.this;
                styledPlayerControlView4.kOOHmYh(styledPlayerControlView4.rpQQ1bZ);
            }
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            if (StyledPlayerControlView.this.gCEutX) {
                StyledPlayerControlView.this.w8CBmK.rrOpSI();
            }
        }

        @Override // com.google.android.exoplayer2.MHwrO.LNd998w
        public void onEvents(MHwrO mHwrO, MHwrO.RFQ3AA8 rfq3aa8) {
            if (rfq3aa8.aXYSYCVY(4, 5)) {
                StyledPlayerControlView.this.cNOKsX();
            }
            if (rfq3aa8.aXYSYCVY(4, 5, 7)) {
                StyledPlayerControlView.this.aB0u11();
            }
            if (rfq3aa8.eszJ2B0a(8)) {
                StyledPlayerControlView.this.sgCXktTD();
            }
            if (rfq3aa8.eszJ2B0a(9)) {
                StyledPlayerControlView.this.rE2D9ww();
            }
            if (rfq3aa8.aXYSYCVY(8, 9, 11, 0, 16, 17, 13)) {
                StyledPlayerControlView.this.pIeOLUO0();
            }
            if (rfq3aa8.aXYSYCVY(11, 0)) {
                StyledPlayerControlView.this.oG3PNj();
            }
            if (rfq3aa8.eszJ2B0a(12)) {
                StyledPlayerControlView.this.u4hrVG5i();
            }
            if (rfq3aa8.eszJ2B0a(2)) {
                StyledPlayerControlView.this.gGesuy64();
            }
        }

        @Override // com.google.android.exoplayer2.ui.AL02fFI.MY3jR
        public void oyaOvpOs(AL02fFI aL02fFI, long j10) {
            if (StyledPlayerControlView.this.xnFvJEz != null) {
                StyledPlayerControlView.this.xnFvJEz.setText(t3jmd7k.YcaGN.oqgjooY(StyledPlayerControlView.this.sRtu3PUY, StyledPlayerControlView.this.ytgMq, j10));
            }
        }

        @Override // com.google.android.exoplayer2.ui.AL02fFI.MY3jR
        public void yxejkub(AL02fFI aL02fFI, long j10, boolean z10) {
            StyledPlayerControlView.this.qIFPdAS = false;
            if (!z10 && StyledPlayerControlView.this.iKLSkMU1 != null) {
                StyledPlayerControlView styledPlayerControlView = StyledPlayerControlView.this;
                styledPlayerControlView.iQPti(styledPlayerControlView.iKLSkMU1, j10);
            }
            StyledPlayerControlView.this.w8CBmK.rrOpSI();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface VVpVRy {
        void yxejkub(int i10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class W7Cnq5 extends RecyclerView.GMtmhHQ {
        public final ImageView gmzPK;
        public final TextView njNibPNp;
        public final TextView vo5p9AUA;

        public W7Cnq5(View view) {
            super(view);
            if (t3jmd7k.YcaGN.eszJ2B0a < 26) {
                view.setFocusable(true);
            }
            this.njNibPNp = (TextView) view.findViewById(U080F.exo_main_text);
            this.vo5p9AUA = (TextView) view.findViewById(U080F.exo_sub_text);
            this.gmzPK = (ImageView) view.findViewById(U080F.exo_icon);
            view.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.ItX6BnZf
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    StyledPlayerControlView.W7Cnq5 w7Cnq5 = this.njNibPNp;
                    StyledPlayerControlView.this.qCP0O(w7Cnq5.getAdapterPosition());
                }
            });
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface XbU7b {
    }

    static {
        OhhnIqrf.eszJ2B0a("goog.exo.ui");
        mMP995 = new float[]{0.25f, 0.5f, 0.75f, 1.0f, 1.25f, 1.5f, 2.0f};
    }

    public StyledPlayerControlView(Context context) {
        this(context, null);
    }

    public static int akPTh9t(TypedArray typedArray, int i10) {
        return typedArray.getInt(JmXmcSi.StyledPlayerControlView_repeat_toggle_modes, i10);
    }

    public static boolean hOK23P5(FgkUs1 fgkUs1, FgkUs1.LNd998w lNd998w) {
        if (fgkUs1.oyaOvpOs() > 100) {
            return false;
        }
        int iOyaOvpOs = fgkUs1.oyaOvpOs();
        for (int i10 = 0; i10 < iOyaOvpOs; i10++) {
            if (fgkUs1.jAM6dcNA(i10, lNd998w).xnFvJEz == -9223372036854775807L) {
                return false;
            }
        }
        return true;
    }

    public static void k1RnCK1W(View view, boolean z10) {
        if (view == null) {
            return;
        }
        if (z10) {
            view.setVisibility(0);
        } else {
            view.setVisibility(8);
        }
    }

    public static void pXVfQS(View view, View.OnClickListener onClickListener) {
        if (view == null) {
            return;
        }
        view.setVisibility(8);
        view.setOnClickListener(onClickListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlaybackSpeed(float f10) {
        MHwrO mHwrO = this.iKLSkMU1;
        if (mHwrO == null) {
            return;
        }
        mHwrO.ivfTYNl(mHwrO.osx7Pl0E().zDWsfFRp(f10));
    }

    public static boolean zlPyDfl(int i10) {
        return i10 == 90 || i10 == 89 || i10 == 85 || i10 == 79 || i10 == 126 || i10 == 127 || i10 == 87 || i10 == 88;
    }

    public final void aB0u11() {
        long jHtsFy;
        long jZ3luKc;
        if (oFBLnx7() && this.pl7gz) {
            MHwrO mHwrO = this.iKLSkMU1;
            if (mHwrO != null) {
                jHtsFy = this.xKNXp + mHwrO.htsFy();
                jZ3luKc = this.xKNXp + mHwrO.z3luKc();
            } else {
                jHtsFy = 0;
                jZ3luKc = 0;
            }
            TextView textView = this.xnFvJEz;
            if (textView != null && !this.qIFPdAS) {
                textView.setText(t3jmd7k.YcaGN.oqgjooY(this.sRtu3PUY, this.ytgMq, jHtsFy));
            }
            AL02fFI aL02fFI = this.cOkM2;
            if (aL02fFI != null) {
                aL02fFI.setPosition(jHtsFy);
                this.cOkM2.setBufferedPosition(jZ3luKc);
            }
            removeCallbacks(this.kEFka3);
            int iOZ7qYn = mHwrO == null ? 1 : mHwrO.oZ7qYn();
            if (mHwrO == null || !mHwrO.gA0EO()) {
                if (iOZ7qYn == 4 || iOZ7qYn == 1) {
                    return;
                }
                postDelayed(this.kEFka3, 1000L);
                return;
            }
            AL02fFI aL02fFI2 = this.cOkM2;
            long jMin = Math.min(aL02fFI2 != null ? aL02fFI2.getPreferredUpdateDelay() : 1000L, 1000 - (jHtsFy % 1000));
            float f10 = mHwrO.osx7Pl0E().njNibPNp;
            postDelayed(this.kEFka3, t3jmd7k.YcaGN.rJCQt16(f10 > 0.0f ? (long) (jMin / f10) : 1000L, this.rVVCuD, 1000L));
        }
    }

    public void ajI4U() {
        View view = this.xINpNt2d;
        if (view != null) {
            view.requestFocus();
        }
    }

    public final void asrpyB() {
        MHwrO mHwrO = this.iKLSkMU1;
        int iWtGiK9b = (int) ((mHwrO != null ? mHwrO.wtGiK9b() : 15000L) / 1000);
        TextView textView = this.pz7TsV;
        if (textView != null) {
            textView.setText(String.valueOf(iWtGiK9b));
        }
        View view = this.fdmP9GD;
        if (view != null) {
            view.setContentDescription(this.yTL1Gt.getQuantityString(NUIvmoc.exo_controls_fastforward_by_amount_description, iWtGiK9b, Integer.valueOf(iWtGiK9b)));
        }
    }

    public final void ax4dV(boolean z10, View view) {
        if (view == null) {
            return;
        }
        view.setEnabled(z10);
        view.setAlpha(z10 ? this.hPPIn : this.tEbMphw);
    }

    public boolean baBvqf() {
        return this.w8CBmK.ceTXybVl();
    }

    public final void bzHsCEa(MHwrO mHwrO) {
        int iOZ7qYn = mHwrO.oZ7qYn();
        if (iOZ7qYn == 1) {
            mHwrO.dUI84();
        } else if (iOZ7qYn == 4) {
            yRhi0ouT(mHwrO, mHwrO.baBvqf(), -9223372036854775807L);
        }
        mHwrO.zDWsfFRp();
    }

    public final void cNOKsX() {
        if (oFBLnx7() && this.pl7gz && this.xINpNt2d != null) {
            if (rCZ0V()) {
                ((ImageView) this.xINpNt2d).setImageDrawable(this.yTL1Gt.getDrawable(com.google.android.exoplayer2.ui.VVpVRy.exo_styled_controls_pause));
                this.xINpNt2d.setContentDescription(this.yTL1Gt.getString(O5Z56VT6.exo_controls_pause_description));
            } else {
                ((ImageView) this.xINpNt2d).setImageDrawable(this.yTL1Gt.getDrawable(com.google.android.exoplayer2.ui.VVpVRy.exo_styled_controls_play));
                this.xINpNt2d.setContentDescription(this.yTL1Gt.getString(O5Z56VT6.exo_controls_play_description));
            }
        }
    }

    public final void cn2fu(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        int i18 = i13 - i11;
        int i19 = i17 - i15;
        if (!(i12 - i10 == i16 - i14 && i18 == i19) && this.t6vEnjR.isShowing()) {
            nZaGFW();
            this.t6vEnjR.update(view, (getWidth() - this.t6vEnjR.getWidth()) - this.fuOP47Cb, (-this.t6vEnjR.getHeight()) - this.fuOP47Cb, -1, -1);
        }
    }

    public final void dhljW() {
        this.rpQQ1bZ.zPJpxWz();
        this.j22Ow9vN.zPJpxWz();
        MHwrO mHwrO = this.iKLSkMU1;
        if (mHwrO != null && mHwrO.oyaOvpOs(30) && this.iKLSkMU1.oyaOvpOs(29)) {
            Kb9URZ kb9URZM7KrVcu = this.iKLSkMU1.m7KrVcu();
            this.j22Ow9vN.rtsRj(wZvYQ(kb9URZM7KrVcu, 1));
            if (this.w8CBmK.eTQUrp(this.n9X1Hwmn)) {
                this.rpQQ1bZ.jAM6dcNA(wZvYQ(kb9URZM7KrVcu, 3));
            } else {
                this.rpQQ1bZ.jAM6dcNA(UhFXwfhx.of());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return yiLiUsMh(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    public void e13FQ6(VVpVRy vVpVRy) {
        this.vo5p9AUA.remove(vVpVRy);
    }

    public final void gGesuy64() {
        dhljW();
        ax4dV(this.rpQQ1bZ.getItemCount() > 0, this.n9X1Hwmn);
    }

    public final void gOqrBax(MHwrO mHwrO) {
        mHwrO.eszJ2B0a();
    }

    public void gbFHS2() {
        Iterator it2 = this.vo5p9AUA.iterator();
        while (it2.hasNext()) {
            ((VVpVRy) it2.next()).yxejkub(getVisibility());
        }
    }

    public MHwrO getPlayer() {
        return this.iKLSkMU1;
    }

    public int getRepeatToggleModes() {
        return this.jG3Kcwxd;
    }

    public boolean getShowShuffleButton() {
        return this.w8CBmK.eTQUrp(this.zigsCJW);
    }

    public boolean getShowSubtitleButton() {
        return this.w8CBmK.eTQUrp(this.n9X1Hwmn);
    }

    public int getShowTimeoutMs() {
        return this.rIHX3;
    }

    public boolean getShowVrButton() {
        return this.w8CBmK.eTQUrp(this.ca3iT);
    }

    public void htsFy() {
        this.w8CBmK.fk0tr();
    }

    public final void iQPti(MHwrO mHwrO, long j10) {
        int iBaBvqf;
        FgkUs1 fgkUs1RrOpSI = mHwrO.rrOpSI();
        if (this.utI2b6 && !fgkUs1RrOpSI.n84TFkA9()) {
            int iOyaOvpOs = fgkUs1RrOpSI.oyaOvpOs();
            iBaBvqf = 0;
            while (true) {
                long jDUI84 = fgkUs1RrOpSI.jAM6dcNA(iBaBvqf, this.qLTwSRg).dUI84();
                if (j10 < jDUI84) {
                    break;
                }
                if (iBaBvqf == iOyaOvpOs - 1) {
                    j10 = jDUI84;
                    break;
                } else {
                    j10 -= jDUI84;
                    iBaBvqf++;
                }
            }
        } else {
            iBaBvqf = mHwrO.baBvqf();
        }
        yRhi0ouT(mHwrO, iBaBvqf, j10);
        aB0u11();
    }

    public final void jNLC3lHE(MHwrO mHwrO) {
        int iOZ7qYn = mHwrO.oZ7qYn();
        if (iOZ7qYn == 1 || iOZ7qYn == 4 || !mHwrO.sMxPLer()) {
            bzHsCEa(mHwrO);
        } else {
            gOqrBax(mHwrO);
        }
    }

    public final void kOOHmYh(RecyclerView.GU39Hcg gU39Hcg) {
        this.cYUiV.setAdapter(gU39Hcg);
        nZaGFW();
        this.gCEutX = false;
        this.t6vEnjR.dismiss();
        this.gCEutX = true;
        this.t6vEnjR.showAsDropDown(this, (getWidth() - this.t6vEnjR.getWidth()) - this.fuOP47Cb, (-this.t6vEnjR.getHeight()) - this.fuOP47Cb);
    }

    public final void nZaGFW() {
        this.cYUiV.measure(0, 0);
        this.t6vEnjR.setWidth(Math.min(this.cYUiV.getMeasuredWidth(), getWidth() - (this.fuOP47Cb * 2)));
        this.t6vEnjR.setHeight(Math.min(getHeight() - (this.fuOP47Cb * 2), this.cYUiV.getMeasuredHeight()));
    }

    public boolean oFBLnx7() {
        return getVisibility() == 0;
    }

    public final void oG3PNj() {
        int i10;
        FgkUs1.LNd998w lNd998w;
        long j10;
        MHwrO mHwrO = this.iKLSkMU1;
        if (mHwrO == null) {
            return;
        }
        boolean z10 = true;
        this.utI2b6 = this.dUMDR3 && hOK23P5(mHwrO.rrOpSI(), this.qLTwSRg);
        long j11 = 0;
        this.xKNXp = 0L;
        FgkUs1 fgkUs1RrOpSI = mHwrO.rrOpSI();
        if (fgkUs1RrOpSI.n84TFkA9()) {
            i10 = 0;
        } else {
            int iBaBvqf = mHwrO.baBvqf();
            boolean z11 = this.utI2b6;
            int i11 = z11 ? 0 : iBaBvqf;
            int iOyaOvpOs = z11 ? fgkUs1RrOpSI.oyaOvpOs() - 1 : iBaBvqf;
            i10 = 0;
            long j12 = 0;
            while (i11 <= iOyaOvpOs) {
                if (i11 == iBaBvqf) {
                    this.xKNXp = t3jmd7k.YcaGN.rD35B(j12);
                }
                fgkUs1RrOpSI.jAM6dcNA(i11, this.qLTwSRg);
                FgkUs1.LNd998w lNd998w2 = this.qLTwSRg;
                if (lNd998w2.xnFvJEz == -9223372036854775807L) {
                    t3jmd7k.MY3jR.osx7Pl0E(this.utI2b6 ^ z10);
                    break;
                }
                int i12 = lNd998w2.cOkM2;
                while (true) {
                    lNd998w = this.qLTwSRg;
                    if (i12 <= lNd998w.sRtu3PUY) {
                        fgkUs1RrOpSI.zPJpxWz(i12, this.lw3QOa);
                        int iJAM6dcNA = this.lw3QOa.jAM6dcNA();
                        int iOsx7Pl0E = this.lw3QOa.osx7Pl0E();
                        while (iJAM6dcNA < iOsx7Pl0E) {
                            long jRjljd6i = this.lw3QOa.rjljd6i(iJAM6dcNA);
                            if (jRjljd6i == Long.MIN_VALUE) {
                                j10 = j11;
                                long j13 = this.lw3QOa.zYD7SXW6;
                                if (j13 != -9223372036854775807L) {
                                    jRjljd6i = j13;
                                }
                                iJAM6dcNA++;
                                j11 = j10;
                            } else {
                                j10 = j11;
                            }
                            long jRJCQt16 = jRjljd6i + this.lw3QOa.rJCQt16();
                            if (jRJCQt16 >= j10) {
                                long[] jArr = this.pLwVUFgf;
                                if (i10 == jArr.length) {
                                    int length = jArr.length == 0 ? 1 : jArr.length * 2;
                                    this.pLwVUFgf = Arrays.copyOf(jArr, length);
                                    this.x7Pg0Y = Arrays.copyOf(this.x7Pg0Y, length);
                                }
                                this.pLwVUFgf[i10] = t3jmd7k.YcaGN.rD35B(j12 + jRJCQt16);
                                this.x7Pg0Y[i10] = this.lw3QOa.rtsRj(iJAM6dcNA);
                                i10++;
                            }
                            iJAM6dcNA++;
                            j11 = j10;
                        }
                        i12++;
                    }
                }
                j12 += lNd998w.xnFvJEz;
                i11++;
                j11 = j11;
                z10 = true;
            }
            j11 = j12;
        }
        long jRD35B = t3jmd7k.YcaGN.rD35B(j11);
        TextView textView = this.bBHqyf;
        if (textView != null) {
            textView.setText(t3jmd7k.YcaGN.oqgjooY(this.sRtu3PUY, this.ytgMq, jRD35B));
        }
        AL02fFI aL02fFI = this.cOkM2;
        if (aL02fFI != null) {
            aL02fFI.setDuration(jRD35B);
            int length2 = this.lMYBjm1Z.length;
            int i13 = i10 + length2;
            long[] jArr2 = this.pLwVUFgf;
            if (i13 > jArr2.length) {
                this.pLwVUFgf = Arrays.copyOf(jArr2, i13);
                this.x7Pg0Y = Arrays.copyOf(this.x7Pg0Y, i13);
            }
            System.arraycopy(this.lMYBjm1Z, 0, this.pLwVUFgf, i10, length2);
            System.arraycopy(this.fhDfH, 0, this.x7Pg0Y, i10, length2);
            this.cOkM2.setAdGroupTimesMs(this.pLwVUFgf, this.x7Pg0Y, i13);
        }
        aB0u11();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.w8CBmK.f4bPf();
        this.pl7gz = true;
        if (baBvqf()) {
            this.w8CBmK.rrOpSI();
        }
        zgyCN88q();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.w8CBmK.myMyVU();
        this.pl7gz = false;
        removeCallbacks(this.kEFka3);
        this.w8CBmK.m7KrVcu();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        this.w8CBmK.sgXstV(z10, i10, i11, i12, i13);
    }

    public void oqgjooY() {
        this.w8CBmK.wtGiK9b();
    }

    public void pGHyP() {
        this.w8CBmK.jNLC3lHE();
    }

    public final void pIeOLUO0() {
        boolean zOyaOvpOs;
        boolean zOyaOvpOs2;
        boolean zOyaOvpOs3;
        boolean zOyaOvpOs4;
        boolean zOyaOvpOs5;
        if (oFBLnx7() && this.pl7gz) {
            MHwrO mHwrO = this.iKLSkMU1;
            if (mHwrO != null) {
                zOyaOvpOs = mHwrO.oyaOvpOs(5);
                zOyaOvpOs3 = mHwrO.oyaOvpOs(7);
                zOyaOvpOs4 = mHwrO.oyaOvpOs(11);
                zOyaOvpOs5 = mHwrO.oyaOvpOs(12);
                zOyaOvpOs2 = mHwrO.oyaOvpOs(9);
            } else {
                zOyaOvpOs = false;
                zOyaOvpOs2 = false;
                zOyaOvpOs3 = false;
                zOyaOvpOs4 = false;
                zOyaOvpOs5 = false;
            }
            if (zOyaOvpOs4) {
                pv6OM();
            }
            if (zOyaOvpOs5) {
                asrpyB();
            }
            ax4dV(zOyaOvpOs3, this.gmzPK);
            ax4dV(zOyaOvpOs4, this.vskcqLTQ);
            ax4dV(zOyaOvpOs5, this.fdmP9GD);
            ax4dV(zOyaOvpOs2, this.zYD7SXW6);
            AL02fFI aL02fFI = this.cOkM2;
            if (aL02fFI != null) {
                aL02fFI.setEnabled(zOyaOvpOs);
            }
        }
    }

    public final void pv6OM() {
        MHwrO mHwrO = this.iKLSkMU1;
        int iE13FQ6 = (int) ((mHwrO != null ? mHwrO.e13FQ6() : SprintConfig.DEFAULT_CACHE_TIMEOUT) / 1000);
        TextView textView = this.dNE3s;
        if (textView != null) {
            textView.setText(String.valueOf(iE13FQ6));
        }
        View view = this.vskcqLTQ;
        if (view != null) {
            view.setContentDescription(this.yTL1Gt.getQuantityString(NUIvmoc.exo_controls_rewind_by_amount_description, iE13FQ6, Integer.valueOf(iE13FQ6)));
        }
    }

    public final void qCP0O(int i10) {
        if (i10 == 0) {
            kOOHmYh(this.pJRO5);
        } else if (i10 == 1) {
            kOOHmYh(this.j22Ow9vN);
        } else {
            this.t6vEnjR.dismiss();
        }
    }

    public final boolean rCZ0V() {
        MHwrO mHwrO = this.iKLSkMU1;
        return (mHwrO == null || mHwrO.oZ7qYn() == 4 || this.iKLSkMU1.oZ7qYn() == 1 || !this.iKLSkMU1.sMxPLer()) ? false : true;
    }

    public final void rE2D9ww() {
        ImageView imageView;
        if (oFBLnx7() && this.pl7gz && (imageView = this.zigsCJW) != null) {
            MHwrO mHwrO = this.iKLSkMU1;
            if (!this.w8CBmK.eTQUrp(imageView)) {
                ax4dV(false, this.zigsCJW);
                return;
            }
            if (mHwrO == null) {
                ax4dV(false, this.zigsCJW);
                this.zigsCJW.setImageDrawable(this.egwiL);
                this.zigsCJW.setContentDescription(this.tsE7SX);
            } else {
                ax4dV(true, this.zigsCJW);
                this.zigsCJW.setImageDrawable(mHwrO.supclA() ? this.jac3rpKK : this.egwiL);
                this.zigsCJW.setContentDescription(mHwrO.supclA() ? this.vzUOf : this.tsE7SX);
            }
        }
    }

    public void rrOpSI(VVpVRy vVpVRy) {
        t3jmd7k.MY3jR.ivfTYNl(vVpVRy);
        this.vo5p9AUA.add(vVpVRy);
    }

    public void setAnimationEnabled(boolean z10) {
        this.w8CBmK.hOK23P5(z10);
    }

    public void setExtraAdGroupMarkers(long[] jArr, boolean[] zArr) {
        if (jArr == null) {
            this.lMYBjm1Z = new long[0];
            this.fhDfH = new boolean[0];
        } else {
            boolean[] zArr2 = (boolean[]) t3jmd7k.MY3jR.ivfTYNl(zArr);
            t3jmd7k.MY3jR.eszJ2B0a(jArr.length == zArr2.length);
            this.lMYBjm1Z = jArr;
            this.fhDfH = zArr2;
        }
        oG3PNj();
    }

    public void setOnFullScreenModeChangedListener(LNd998w lNd998w) {
        k1RnCK1W(this.fUgw8K, lNd998w != null);
        k1RnCK1W(this.vuQglJb, lNd998w != null);
    }

    public void setPlayer(MHwrO mHwrO) {
        t3jmd7k.MY3jR.osx7Pl0E(Looper.myLooper() == Looper.getMainLooper());
        t3jmd7k.MY3jR.eszJ2B0a(mHwrO == null || mHwrO.hOK23P5() == Looper.getMainLooper());
        MHwrO mHwrO2 = this.iKLSkMU1;
        if (mHwrO2 == mHwrO) {
            return;
        }
        if (mHwrO2 != null) {
            mHwrO2.uTIfLNK0(this.njNibPNp);
        }
        this.iKLSkMU1 = mHwrO;
        if (mHwrO != null) {
            mHwrO.dhljW(this.njNibPNp);
        }
        zgyCN88q();
    }

    public void setRepeatToggleModes(int i10) {
        this.jG3Kcwxd = i10;
        MHwrO mHwrO = this.iKLSkMU1;
        if (mHwrO != null) {
            int iFk0tr = mHwrO.fk0tr();
            if (i10 == 0 && iFk0tr != 0) {
                this.iKLSkMU1.zlPyDfl(0);
            } else if (i10 == 1 && iFk0tr == 2) {
                this.iKLSkMU1.zlPyDfl(1);
            } else if (i10 == 2 && iFk0tr == 1) {
                this.iKLSkMU1.zlPyDfl(2);
            }
        }
        this.w8CBmK.yiLiUsMh(this.i2VlO, i10 != 0);
        sgCXktTD();
    }

    public void setShowFastForwardButton(boolean z10) {
        this.w8CBmK.yiLiUsMh(this.fdmP9GD, z10);
        pIeOLUO0();
    }

    public void setShowMultiWindowTimeBar(boolean z10) {
        this.dUMDR3 = z10;
        oG3PNj();
    }

    public void setShowNextButton(boolean z10) {
        this.w8CBmK.yiLiUsMh(this.zYD7SXW6, z10);
        pIeOLUO0();
    }

    public void setShowPreviousButton(boolean z10) {
        this.w8CBmK.yiLiUsMh(this.gmzPK, z10);
        pIeOLUO0();
    }

    public void setShowRewindButton(boolean z10) {
        this.w8CBmK.yiLiUsMh(this.vskcqLTQ, z10);
        pIeOLUO0();
    }

    public void setShowShuffleButton(boolean z10) {
        this.w8CBmK.yiLiUsMh(this.zigsCJW, z10);
        rE2D9ww();
    }

    public void setShowSubtitleButton(boolean z10) {
        this.w8CBmK.yiLiUsMh(this.n9X1Hwmn, z10);
    }

    public void setShowTimeoutMs(int i10) {
        this.rIHX3 = i10;
        if (baBvqf()) {
            this.w8CBmK.rrOpSI();
        }
    }

    public void setShowVrButton(boolean z10) {
        this.w8CBmK.yiLiUsMh(this.ca3iT, z10);
    }

    public void setTimeBarMinUpdateInterval(int i10) {
        this.rVVCuD = t3jmd7k.YcaGN.mTWLV(i10, 16, 1000);
    }

    public void setVrButtonListener(View.OnClickListener onClickListener) {
        View view = this.ca3iT;
        if (view != null) {
            view.setOnClickListener(onClickListener);
            ax4dV(onClickListener != null, this.ca3iT);
        }
    }

    public final void sgCXktTD() {
        ImageView imageView;
        if (oFBLnx7() && this.pl7gz && (imageView = this.i2VlO) != null) {
            if (this.jG3Kcwxd == 0) {
                ax4dV(false, imageView);
                return;
            }
            MHwrO mHwrO = this.iKLSkMU1;
            if (mHwrO == null) {
                ax4dV(false, imageView);
                this.i2VlO.setImageDrawable(this.nhkrxQ);
                this.i2VlO.setContentDescription(this.lxTJQA);
                return;
            }
            ax4dV(true, imageView);
            int iFk0tr = mHwrO.fk0tr();
            if (iFk0tr == 0) {
                this.i2VlO.setImageDrawable(this.nhkrxQ);
                this.i2VlO.setContentDescription(this.lxTJQA);
            } else if (iFk0tr == 1) {
                this.i2VlO.setImageDrawable(this.gzG2nSGx);
                this.i2VlO.setContentDescription(this.c7YX1WU9);
            } else {
                if (iFk0tr != 2) {
                    return;
                }
                this.i2VlO.setImageDrawable(this.aunfN);
                this.i2VlO.setContentDescription(this.unpHX);
            }
        }
    }

    public final void u4hrVG5i() {
        MHwrO mHwrO = this.iKLSkMU1;
        if (mHwrO == null) {
            return;
        }
        this.pJRO5.uTIfLNK0(mHwrO.osx7Pl0E().njNibPNp);
        this.v89owQ.qLLw0g(0, this.pJRO5.zPJpxWz());
    }

    public final UhFXwfhx wZvYQ(Kb9URZ kb9URZ, int i10) {
        UhFXwfhx.MY3jR mY3jR = new UhFXwfhx.MY3jR();
        UhFXwfhx uhFXwfhxAXYSYCVY = kb9URZ.aXYSYCVY();
        for (int i11 = 0; i11 < uhFXwfhxAXYSYCVY.size(); i11++) {
            Kb9URZ.MY3jR mY3jR2 = (Kb9URZ.MY3jR) uhFXwfhxAXYSYCVY.get(i11);
            if (mY3jR2.eLbhX59K() == i10) {
                DrXCNOo9 drXCNOo9AXYSYCVY = mY3jR2.aXYSYCVY();
                for (int i12 = 0; i12 < drXCNOo9AXYSYCVY.njNibPNp; i12++) {
                    if (mY3jR2.osx7Pl0E(i12)) {
                        mY3jR.eszJ2B0a(new Lx1jI(kb9URZ, i11, i12, this.e6J7pX.eszJ2B0a(drXCNOo9AXYSYCVY.eLbhX59K(i12))));
                    }
                }
            }
        }
        return mY3jR.ivfTYNl();
    }

    public final void yRhi0ouT(MHwrO mHwrO, int i10, long j10) {
        mHwrO.bzHsCEa(i10, j10);
    }

    public boolean yiLiUsMh(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        MHwrO mHwrO = this.iKLSkMU1;
        if (mHwrO == null || !zlPyDfl(keyCode)) {
            return false;
        }
        if (keyEvent.getAction() != 0) {
            return true;
        }
        if (keyCode == 90) {
            if (mHwrO.oZ7qYn() == 4) {
                return true;
            }
            mHwrO.egsKh();
            return true;
        }
        if (keyCode == 89) {
            mHwrO.cn2fu();
            return true;
        }
        if (keyEvent.getRepeatCount() != 0) {
            return true;
        }
        if (keyCode == 79 || keyCode == 85) {
            jNLC3lHE(mHwrO);
            return true;
        }
        if (keyCode == 87) {
            mHwrO.yiLiUsMh();
            return true;
        }
        if (keyCode == 88) {
            mHwrO.sgXstV();
            return true;
        }
        if (keyCode == 126) {
            bzHsCEa(mHwrO);
            return true;
        }
        if (keyCode != 127) {
            return true;
        }
        gOqrBax(mHwrO);
        return true;
    }

    public void zgyCN88q() {
        cNOKsX();
        pIeOLUO0();
        sgCXktTD();
        rE2D9ww();
        gGesuy64();
        u4hrVG5i();
        oG3PNj();
    }

    public StyledPlayerControlView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public StyledPlayerControlView(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, attributeSet);
    }

    public StyledPlayerControlView(Context context, AttributeSet attributeSet, int i10, AttributeSet attributeSet2) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        TextView textView;
        boolean z19;
        super(context, attributeSet, i10);
        int resourceId = Gyx10a.exo_styled_player_control_view;
        this.rIHX3 = 5000;
        this.jG3Kcwxd = 0;
        this.rVVCuD = 200;
        if (attributeSet2 != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, JmXmcSi.StyledPlayerControlView, i10, 0);
            try {
                resourceId = typedArrayObtainStyledAttributes.getResourceId(JmXmcSi.StyledPlayerControlView_controller_layout_id, resourceId);
                this.rIHX3 = typedArrayObtainStyledAttributes.getInt(JmXmcSi.StyledPlayerControlView_show_timeout, this.rIHX3);
                this.jG3Kcwxd = akPTh9t(typedArrayObtainStyledAttributes, this.jG3Kcwxd);
                boolean z20 = typedArrayObtainStyledAttributes.getBoolean(JmXmcSi.StyledPlayerControlView_show_rewind_button, true);
                boolean z21 = typedArrayObtainStyledAttributes.getBoolean(JmXmcSi.StyledPlayerControlView_show_fastforward_button, true);
                boolean z22 = typedArrayObtainStyledAttributes.getBoolean(JmXmcSi.StyledPlayerControlView_show_previous_button, true);
                boolean z23 = typedArrayObtainStyledAttributes.getBoolean(JmXmcSi.StyledPlayerControlView_show_next_button, true);
                boolean z24 = typedArrayObtainStyledAttributes.getBoolean(JmXmcSi.StyledPlayerControlView_show_shuffle_button, false);
                boolean z25 = typedArrayObtainStyledAttributes.getBoolean(JmXmcSi.StyledPlayerControlView_show_subtitle_button, false);
                boolean z26 = typedArrayObtainStyledAttributes.getBoolean(JmXmcSi.StyledPlayerControlView_show_vr_button, false);
                setTimeBarMinUpdateInterval(typedArrayObtainStyledAttributes.getInt(JmXmcSi.StyledPlayerControlView_time_bar_min_update_interval, this.rVVCuD));
                boolean z27 = typedArrayObtainStyledAttributes.getBoolean(JmXmcSi.StyledPlayerControlView_animation_enabled, true);
                typedArrayObtainStyledAttributes.recycle();
                z11 = z24;
                z12 = z25;
                z10 = z26;
                z14 = z20;
                z15 = z21;
                z16 = z22;
                z13 = z27;
                z17 = z23;
            } catch (Throwable th2) {
                typedArrayObtainStyledAttributes.recycle();
                throw th2;
            }
        } else {
            z10 = false;
            z11 = false;
            z12 = false;
            z13 = true;
            z14 = true;
            z15 = true;
            z16 = true;
            z17 = true;
        }
        LayoutInflater.from(context).inflate(resourceId, this);
        setDescendantFocusability(262144);
        RFQ3AA8 rfq3aa8 = new RFQ3AA8();
        this.njNibPNp = rfq3aa8;
        this.vo5p9AUA = new CopyOnWriteArrayList();
        this.lw3QOa = new FgkUs1.AAnYcst();
        this.qLTwSRg = new FgkUs1.LNd998w();
        StringBuilder sb2 = new StringBuilder();
        this.sRtu3PUY = sb2;
        this.ytgMq = new Formatter(sb2, Locale.getDefault());
        this.pLwVUFgf = new long[0];
        this.x7Pg0Y = new boolean[0];
        this.lMYBjm1Z = new long[0];
        this.fhDfH = new boolean[0];
        this.kEFka3 = new Runnable() { // from class: com.google.android.exoplayer2.ui.LksRT6
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.aB0u11();
            }
        };
        this.bBHqyf = (TextView) findViewById(U080F.exo_duration);
        this.xnFvJEz = (TextView) findViewById(U080F.exo_position);
        ImageView imageView = (ImageView) findViewById(U080F.exo_subtitle);
        this.n9X1Hwmn = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(rfq3aa8);
        }
        ImageView imageView2 = (ImageView) findViewById(U080F.exo_fullscreen);
        this.fUgw8K = imageView2;
        pXVfQS(imageView2, new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.RkdvoZ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.supclA(view);
            }
        });
        ImageView imageView3 = (ImageView) findViewById(U080F.exo_minimal_fullscreen);
        this.vuQglJb = imageView3;
        pXVfQS(imageView3, new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.RkdvoZ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.supclA(view);
            }
        });
        View viewFindViewById = findViewById(U080F.exo_settings);
        this.iSYsk6K = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(rfq3aa8);
        }
        View viewFindViewById2 = findViewById(U080F.exo_playback_speed);
        this.p6iT88D = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(rfq3aa8);
        }
        View viewFindViewById3 = findViewById(U080F.exo_audio_track);
        this.wF4dOnYr = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(rfq3aa8);
        }
        int i11 = U080F.exo_progress;
        AL02fFI aL02fFI = (AL02fFI) findViewById(i11);
        View viewFindViewById4 = findViewById(U080F.exo_progress_placeholder);
        if (aL02fFI != null) {
            this.cOkM2 = aL02fFI;
            z18 = z10;
            textView = null;
        } else if (viewFindViewById4 != null) {
            z18 = z10;
            textView = null;
            DefaultTimeBar defaultTimeBar = new DefaultTimeBar(context, null, 0, attributeSet2, AXWzg4r.ExoStyledControls_TimeBar);
            defaultTimeBar.setId(i11);
            defaultTimeBar.setLayoutParams(viewFindViewById4.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById4.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById4);
            viewGroup.removeView(viewFindViewById4);
            viewGroup.addView(defaultTimeBar, iIndexOfChild);
            this.cOkM2 = defaultTimeBar;
        } else {
            z18 = z10;
            textView = null;
            this.cOkM2 = null;
        }
        AL02fFI aL02fFI2 = this.cOkM2;
        if (aL02fFI2 != null) {
            aL02fFI2.eszJ2B0a(rfq3aa8);
        }
        View viewFindViewById5 = findViewById(U080F.exo_play_pause);
        this.xINpNt2d = viewFindViewById5;
        if (viewFindViewById5 != null) {
            viewFindViewById5.setOnClickListener(rfq3aa8);
        }
        View viewFindViewById6 = findViewById(U080F.exo_prev);
        this.gmzPK = viewFindViewById6;
        if (viewFindViewById6 != null) {
            viewFindViewById6.setOnClickListener(rfq3aa8);
        }
        View viewFindViewById7 = findViewById(U080F.exo_next);
        this.zYD7SXW6 = viewFindViewById7;
        if (viewFindViewById7 != null) {
            viewFindViewById7.setOnClickListener(rfq3aa8);
        }
        Typeface typefaceOZ7qYn = z6zhp7pd.GU39Hcg.oZ7qYn(context, SFMiYa.roboto_medium_numbers);
        View viewFindViewById8 = findViewById(U080F.exo_rew);
        TextView textView2 = viewFindViewById8 == null ? (TextView) findViewById(U080F.exo_rew_with_amount) : textView;
        this.dNE3s = textView2;
        if (textView2 != null) {
            textView2.setTypeface(typefaceOZ7qYn);
        }
        viewFindViewById8 = viewFindViewById8 == null ? textView2 : viewFindViewById8;
        this.vskcqLTQ = viewFindViewById8;
        if (viewFindViewById8 != null) {
            viewFindViewById8.setOnClickListener(rfq3aa8);
        }
        View viewFindViewById9 = findViewById(U080F.exo_ffwd);
        TextView textView3 = viewFindViewById9 == null ? (TextView) findViewById(U080F.exo_ffwd_with_amount) : textView;
        this.pz7TsV = textView3;
        if (textView3 != null) {
            textView3.setTypeface(typefaceOZ7qYn);
        }
        viewFindViewById9 = viewFindViewById9 == null ? textView3 : viewFindViewById9;
        this.fdmP9GD = viewFindViewById9;
        if (viewFindViewById9 != null) {
            viewFindViewById9.setOnClickListener(rfq3aa8);
        }
        ImageView imageView4 = (ImageView) findViewById(U080F.exo_repeat_toggle);
        this.i2VlO = imageView4;
        if (imageView4 != null) {
            imageView4.setOnClickListener(rfq3aa8);
        }
        ImageView imageView5 = (ImageView) findViewById(U080F.exo_shuffle);
        this.zigsCJW = imageView5;
        if (imageView5 != null) {
            imageView5.setOnClickListener(rfq3aa8);
        }
        Resources resources = context.getResources();
        this.yTL1Gt = resources;
        this.hPPIn = resources.getInteger(VI3TfJlk.exo_media_button_opacity_percentage_enabled) / 100.0f;
        this.tEbMphw = this.yTL1Gt.getInteger(VI3TfJlk.exo_media_button_opacity_percentage_disabled) / 100.0f;
        View viewFindViewById10 = findViewById(U080F.exo_vr);
        this.ca3iT = viewFindViewById10;
        if (viewFindViewById10 != null) {
            ax4dV(false, viewFindViewById10);
        }
        FsJiNjAN fsJiNjAN = new FsJiNjAN(this);
        this.w8CBmK = fsJiNjAN;
        fsJiNjAN.hOK23P5(z13);
        this.v89owQ = new GU39Hcg(new String[]{this.yTL1Gt.getString(O5Z56VT6.exo_controls_playback_speed), this.yTL1Gt.getString(O5Z56VT6.exo_track_selection_title_audio)}, new Drawable[]{this.yTL1Gt.getDrawable(com.google.android.exoplayer2.ui.VVpVRy.exo_styled_controls_speed), this.yTL1Gt.getDrawable(com.google.android.exoplayer2.ui.VVpVRy.exo_styled_controls_audiotrack)});
        this.fuOP47Cb = this.yTL1Gt.getDimensionPixelSize(com.google.android.exoplayer2.ui.Bv3FS.exo_settings_offset);
        RecyclerView recyclerView = (RecyclerView) LayoutInflater.from(context).inflate(Gyx10a.exo_styled_settings_list, (ViewGroup) null);
        this.cYUiV = recyclerView;
        recyclerView.setAdapter(this.v89owQ);
        this.cYUiV.setLayoutManager(new LinearLayoutManager(getContext()));
        PopupWindow popupWindow = new PopupWindow((View) this.cYUiV, -2, -2, true);
        this.t6vEnjR = popupWindow;
        if (t3jmd7k.YcaGN.eszJ2B0a < 23) {
            z19 = false;
            popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        } else {
            z19 = false;
        }
        this.t6vEnjR.setOnDismissListener(rfq3aa8);
        this.gCEutX = true;
        this.e6J7pX = new com.google.android.exoplayer2.ui.XbU7b(getResources());
        this.rNBr2J6 = this.yTL1Gt.getDrawable(com.google.android.exoplayer2.ui.VVpVRy.exo_styled_controls_subtitle_on);
        this.gWHlGdCk = this.yTL1Gt.getDrawable(com.google.android.exoplayer2.ui.VVpVRy.exo_styled_controls_subtitle_off);
        this.mmRtg = this.yTL1Gt.getString(O5Z56VT6.exo_controls_cc_enabled_description);
        this.iAc5tE = this.yTL1Gt.getString(O5Z56VT6.exo_controls_cc_disabled_description);
        this.rpQQ1bZ = new JQAVH();
        this.j22Ow9vN = new AAnYcst();
        this.pJRO5 = new N1vNRFSd(this.yTL1Gt.getStringArray(com.google.android.exoplayer2.ui.JQAVH.exo_controls_playback_speeds), mMP995);
        this.jjhZYMmG = this.yTL1Gt.getDrawable(com.google.android.exoplayer2.ui.VVpVRy.exo_styled_controls_fullscreen_exit);
        this.xDFeab8G = this.yTL1Gt.getDrawable(com.google.android.exoplayer2.ui.VVpVRy.exo_styled_controls_fullscreen_enter);
        this.nhkrxQ = this.yTL1Gt.getDrawable(com.google.android.exoplayer2.ui.VVpVRy.exo_styled_controls_repeat_off);
        this.gzG2nSGx = this.yTL1Gt.getDrawable(com.google.android.exoplayer2.ui.VVpVRy.exo_styled_controls_repeat_one);
        this.aunfN = this.yTL1Gt.getDrawable(com.google.android.exoplayer2.ui.VVpVRy.exo_styled_controls_repeat_all);
        this.jac3rpKK = this.yTL1Gt.getDrawable(com.google.android.exoplayer2.ui.VVpVRy.exo_styled_controls_shuffle_on);
        this.egwiL = this.yTL1Gt.getDrawable(com.google.android.exoplayer2.ui.VVpVRy.exo_styled_controls_shuffle_off);
        this.kTQyJgB = this.yTL1Gt.getString(O5Z56VT6.exo_controls_fullscreen_exit_description);
        this.qfNLGfG = this.yTL1Gt.getString(O5Z56VT6.exo_controls_fullscreen_enter_description);
        this.lxTJQA = this.yTL1Gt.getString(O5Z56VT6.exo_controls_repeat_off_description);
        this.c7YX1WU9 = this.yTL1Gt.getString(O5Z56VT6.exo_controls_repeat_one_description);
        this.unpHX = this.yTL1Gt.getString(O5Z56VT6.exo_controls_repeat_all_description);
        this.vzUOf = this.yTL1Gt.getString(O5Z56VT6.exo_controls_shuffle_on_description);
        this.tsE7SX = this.yTL1Gt.getString(O5Z56VT6.exo_controls_shuffle_off_description);
        this.w8CBmK.yiLiUsMh((ViewGroup) findViewById(U080F.exo_bottom_bar), true);
        this.w8CBmK.yiLiUsMh(viewFindViewById9, z15);
        this.w8CBmK.yiLiUsMh(this.vskcqLTQ, z14);
        this.w8CBmK.yiLiUsMh(this.gmzPK, z16);
        this.w8CBmK.yiLiUsMh(this.zYD7SXW6, z17);
        this.w8CBmK.yiLiUsMh(imageView5, z11);
        this.w8CBmK.yiLiUsMh(this.n9X1Hwmn, z12);
        this.w8CBmK.yiLiUsMh(viewFindViewById10, z18);
        this.w8CBmK.yiLiUsMh(imageView4, this.jG3Kcwxd != 0 ? true : z19);
        addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.google.android.exoplayer2.ui.IMpOqqn
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
                this.njNibPNp.cn2fu(view, i12, i13, i14, i15, i16, i17, i18, i19);
            }
        });
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class JQAVH extends Bv3FS {
        public JQAVH() {
            super();
        }

        public static /* synthetic */ void rJCQt16(JQAVH jqavh, View view) {
            if (StyledPlayerControlView.this.iKLSkMU1 != null) {
                nr8mxeqi.RkdvoZ rkdvoZBsO5Vo = StyledPlayerControlView.this.iKLSkMU1.bsO5Vo();
                StyledPlayerControlView.this.iKLSkMU1.n84TFkA9(rkdvoZBsO5Vo.eLbhX59K().jdF33N(new GAJbYy.MY3jR().q1ORKN(rkdvoZBsO5Vo.c7YX1WU9).eszJ2B0a(3).ivfTYNl()).mK94T());
                StyledPlayerControlView.this.t6vEnjR.dismiss();
            }
        }

        public void jAM6dcNA(List list) {
            boolean z10 = false;
            for (int i10 = 0; i10 < list.size(); i10++) {
                if (((Lx1jI) list.get(i10)).eszJ2B0a()) {
                    z10 = true;
                    break;
                }
            }
            if (StyledPlayerControlView.this.n9X1Hwmn != null) {
                ImageView imageView = StyledPlayerControlView.this.n9X1Hwmn;
                StyledPlayerControlView styledPlayerControlView = StyledPlayerControlView.this;
                imageView.setImageDrawable(z10 ? styledPlayerControlView.rNBr2J6 : styledPlayerControlView.gWHlGdCk);
                StyledPlayerControlView.this.n9X1Hwmn.setContentDescription(z10 ? StyledPlayerControlView.this.mmRtg : StyledPlayerControlView.this.iAc5tE);
            }
            this.njNibPNp = list;
        }

        @Override // com.google.android.exoplayer2.ui.StyledPlayerControlView.Bv3FS
        public void q1ORKN(HicDZW hicDZW) {
            boolean z10;
            hicDZW.njNibPNp.setText(O5Z56VT6.exo_track_selection_none);
            int i10 = 0;
            while (true) {
                if (i10 >= this.njNibPNp.size()) {
                    z10 = true;
                    break;
                } else {
                    if (((Lx1jI) this.njNibPNp.get(i10)).eszJ2B0a()) {
                        z10 = false;
                        break;
                    }
                    i10++;
                }
            }
            hicDZW.vo5p9AUA.setVisibility(z10 ? 0 : 4);
            hicDZW.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.GMtmhHQ
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    StyledPlayerControlView.JQAVH.rJCQt16(this.njNibPNp, view);
                }
            });
        }

        @Override // com.google.android.exoplayer2.ui.StyledPlayerControlView.Bv3FS, androidx.recyclerview.widget.RecyclerView.GU39Hcg
        /* JADX INFO: renamed from: qLLw0g */
        public void onBindViewHolder(HicDZW hicDZW, int i10) {
            super.onBindViewHolder(hicDZW, i10);
            if (i10 > 0) {
                hicDZW.vo5p9AUA.setVisibility(((Lx1jI) this.njNibPNp.get(i10 + (-1))).eszJ2B0a() ? 0 : 4);
            }
        }

        @Override // com.google.android.exoplayer2.ui.StyledPlayerControlView.Bv3FS
        public void mTWLV(String str) {
        }
    }

    public void setProgressUpdateListener(XbU7b xbU7b) {
    }

    public final void supclA(View view) {
    }
}
