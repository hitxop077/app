package p705x6;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.paymentsettings.common.widget.CircularImageView;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR extends RecyclerView.GU39Hcg {
    public ArrayList gmzPK;
    public p734y6.MY3jR njNibPNp;
    public final Context vo5p9AUA;
    public final p676w6.RFQ3AA8 xINpNt2d;
    public final FragmentManager zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements View.OnClickListener {
        public final /* synthetic */ p676w6.MY3jR njNibPNp;
        public final /* synthetic */ C2332MY3jR vo5p9AUA;

        public AAnYcst(p676w6.MY3jR mY3jR, C2332MY3jR c2332MY3jR) {
            this.njNibPNp = mY3jR;
            this.vo5p9AUA = c2332MY3jR;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            p676w6.MY3jR mY3jR = this.njNibPNp;
            if (mY3jR != null) {
                Boolean boolValueOf = mY3jR != null ? Boolean.valueOf(mY3jR.isSelected()) : null;
                if (boolValueOf == null) {
                    Intrinsics.throwNpe();
                }
                mY3jR.setSelected(!boolValueOf.booleanValue());
            }
            if (this.njNibPNp.isSelected()) {
                LinearLayout linearLayoutMK94T = this.vo5p9AUA.mK94T();
                if (linearLayoutMK94T != null) {
                    linearLayoutMK94T.setVisibility(0);
                }
                this.vo5p9AUA.eImdmIyv().setImageResource(p526r6.AAnYcst.ic_arrow_up_24px);
                return;
            }
            LinearLayout linearLayoutMK94T2 = this.vo5p9AUA.mK94T();
            if (linearLayoutMK94T2 != null) {
                linearLayoutMK94T2.setVisibility(8);
            }
            this.vo5p9AUA.eImdmIyv().setImageResource(p526r6.AAnYcst.ic_arrow_down_24px);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements View.OnClickListener {
        public final /* synthetic */ int gmzPK;
        public final /* synthetic */ p676w6.MY3jR vo5p9AUA;
        public final /* synthetic */ C2332MY3jR zYD7SXW6;

        public GU39Hcg(p676w6.MY3jR mY3jR, int i10, C2332MY3jR c2332MY3jR) {
            this.vo5p9AUA = mY3jR;
            this.gmzPK = i10;
            this.zYD7SXW6 = c2332MY3jR;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MY3jR.this.jAM6dcNA(this.vo5p9AUA, 3, this.gmzPK, this.zYD7SXW6);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW implements p676w6.AAnYcst {
        public final /* synthetic */ int gmzPK;
        public final /* synthetic */ int vo5p9AUA;
        public final /* synthetic */ C2332MY3jR xINpNt2d;
        public final /* synthetic */ p676w6.MY3jR zYD7SXW6;

        public HicDZW(int i10, int i11, p676w6.MY3jR mY3jR, C2332MY3jR c2332MY3jR) {
            this.vo5p9AUA = i10;
            this.gmzPK = i11;
            this.zYD7SXW6 = mY3jR;
            this.xINpNt2d = c2332MY3jR;
        }

        @Override // p676w6.AAnYcst
        public void onDismiss() {
            w6.AAnYcst.MY3jR.eszJ2B0a(this);
        }

        @Override // p676w6.AAnYcst
        public void onNegative() {
            p734y6.MY3jR mY3jR;
            p734y6.MY3jR mY3jR2 = MY3jR.this.njNibPNp;
            if (!(mY3jR2 != null ? mY3jR2.isAdded() : false) || (mY3jR = MY3jR.this.njNibPNp) == null) {
                return;
            }
            mY3jR.dismiss();
        }

        @Override // p676w6.AAnYcst
        public void onPositive() {
            p734y6.MY3jR mY3jR;
            p676w6.RFQ3AA8 rfq3aa8QLLw0g = MY3jR.this.qLLw0g();
            ArrayList<String> mUserNameList = ((p676w6.MY3jR) MY3jR.this.getList().get(this.vo5p9AUA)).getMUserNameList();
            rfq3aa8QLLw0g.aXYSYCVY(mUserNameList != null ? mUserNameList.get(this.gmzPK - 1) : null, ((p676w6.MY3jR) MY3jR.this.getList().get(this.vo5p9AUA)).getMBankChannelCode());
            ArrayList<String> mUserNameList2 = ((p676w6.MY3jR) MY3jR.this.getList().get(this.vo5p9AUA)).getMUserNameList();
            if (mUserNameList2 != null) {
                mUserNameList2.remove(this.gmzPK - 1);
            }
            MY3jR.this.q1ORKN(this.zYD7SXW6, this.vo5p9AUA, this.xINpNt2d);
            MY3jR.this.notifyItemChanged(this.vo5p9AUA);
            p734y6.MY3jR mY3jR2 = MY3jR.this.njNibPNp;
            if (!(mY3jR2 != null ? mY3jR2.isAdded() : false) || (mY3jR = MY3jR.this.njNibPNp) == null) {
                return;
            }
            mY3jR.dismiss();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements View.OnClickListener {
        public final /* synthetic */ int gmzPK;
        public final /* synthetic */ p676w6.MY3jR vo5p9AUA;
        public final /* synthetic */ C2332MY3jR zYD7SXW6;

        public LNd998w(p676w6.MY3jR mY3jR, int i10, C2332MY3jR c2332MY3jR) {
            this.vo5p9AUA = mY3jR;
            this.gmzPK = i10;
            this.zYD7SXW6 = c2332MY3jR;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MY3jR.this.jAM6dcNA(this.vo5p9AUA, 1, this.gmzPK, this.zYD7SXW6);
        }
    }

    /* JADX INFO: renamed from: x6.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public final class C2332MY3jR extends RecyclerView.GMtmhHQ {
        public final ImageView bBHqyf;
        public final ImageView cOkM2;
        public final TextView ca3iT;
        public final View dNE3s;
        public final LinearLayout fdmP9GD;
        public final ImageView gmzPK;
        public final TextView i2VlO;
        public final CircularImageView njNibPNp;
        public final View pz7TsV;
        public final /* synthetic */ MY3jR sRtu3PUY;
        public final TextView vo5p9AUA;
        public final LinearLayout vskcqLTQ;
        public final LinearLayout xINpNt2d;
        public final ImageView xnFvJEz;
        public final LinearLayout zYD7SXW6;
        public final TextView zigsCJW;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2332MY3jR(MY3jR mY3jR, View itemView) {
            super(itemView);
            Intrinsics.checkParameterIsNotNull(itemView, "itemView");
            this.sRtu3PUY = mY3jR;
            this.njNibPNp = (CircularImageView) itemView.findViewById(p526r6.RFQ3AA8.civ_bank_logo_parent_pas);
            this.vo5p9AUA = (TextView) itemView.findViewById(p526r6.RFQ3AA8.tv_bank_name_parent_pas);
            this.gmzPK = (ImageView) itemView.findViewById(p526r6.RFQ3AA8.iv_show_hide_list_parent_pas);
            this.zYD7SXW6 = (LinearLayout) itemView.findViewById(p526r6.RFQ3AA8.ll_child_item);
            this.xINpNt2d = (LinearLayout) itemView.findViewById(p526r6.RFQ3AA8.ll_userId_group_1);
            this.fdmP9GD = (LinearLayout) itemView.findViewById(p526r6.RFQ3AA8.ll_userId_group_2);
            this.vskcqLTQ = (LinearLayout) itemView.findViewById(p526r6.RFQ3AA8.ll_userId_group_3);
            this.pz7TsV = itemView.findViewById(p526r6.RFQ3AA8.v_seperator_1_parent_item);
            this.dNE3s = itemView.findViewById(p526r6.RFQ3AA8.v_seperator_2_parent_item);
            this.i2VlO = (TextView) itemView.findViewById(p526r6.RFQ3AA8.tv_user_name_1_pas);
            this.zigsCJW = (TextView) itemView.findViewById(p526r6.RFQ3AA8.tv_user_name_2_pas);
            this.ca3iT = (TextView) itemView.findViewById(p526r6.RFQ3AA8.tv_user_name_3_pas);
            this.bBHqyf = (ImageView) itemView.findViewById(p526r6.RFQ3AA8.iv_delete_user_name_1_pas);
            this.xnFvJEz = (ImageView) itemView.findViewById(p526r6.RFQ3AA8.iv_delete_user_name_2_pas);
            this.cOkM2 = (ImageView) itemView.findViewById(p526r6.RFQ3AA8.iv_delete_user_name_3_pas);
        }

        public final ImageView bsO5Vo() {
            return this.bBHqyf;
        }

        public final ImageView c1pvtY() {
            return this.cOkM2;
        }

        public final View ceTXybVl() {
            return this.pz7TsV;
        }

        public final View d3penA() {
            return this.dNE3s;
        }

        public final ImageView eImdmIyv() {
            return this.gmzPK;
        }

        public final LinearLayout eTQUrp() {
            return this.xINpNt2d;
        }

        public final TextView egsKh() {
            return this.ca3iT;
        }

        public final TextView fk0tr() {
            return this.i2VlO;
        }

        public final TextView jdF33N() {
            return this.vo5p9AUA;
        }

        public final LinearLayout mK94T() {
            return this.zYD7SXW6;
        }

        public final CircularImageView n84TFkA9() {
            return this.njNibPNp;
        }

        public final LinearLayout nyeBEo() {
            return this.fdmP9GD;
        }

        public final ImageView sMxPLer() {
            return this.xnFvJEz;
        }

        public final LinearLayout wtGiK9b() {
            return this.vskcqLTQ;
        }

        public final TextView z3luKc() {
            return this.zigsCJW;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements View.OnClickListener {
        public final /* synthetic */ int gmzPK;
        public final /* synthetic */ p676w6.MY3jR vo5p9AUA;
        public final /* synthetic */ C2332MY3jR zYD7SXW6;

        public N1vNRFSd(p676w6.MY3jR mY3jR, int i10, C2332MY3jR c2332MY3jR) {
            this.vo5p9AUA = mY3jR;
            this.gmzPK = i10;
            this.zYD7SXW6 = c2332MY3jR;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MY3jR.this.jAM6dcNA(this.vo5p9AUA, 2, this.gmzPK, this.zYD7SXW6);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements View.OnClickListener {
        public final /* synthetic */ int gmzPK;
        public final /* synthetic */ p676w6.MY3jR vo5p9AUA;
        public final /* synthetic */ C2332MY3jR zYD7SXW6;

        public RFQ3AA8(p676w6.MY3jR mY3jR, int i10, C2332MY3jR c2332MY3jR) {
            this.vo5p9AUA = mY3jR;
            this.gmzPK = i10;
            this.zYD7SXW6 = c2332MY3jR;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MY3jR.this.jAM6dcNA(this.vo5p9AUA, 1, this.gmzPK, this.zYD7SXW6);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements View.OnClickListener {
        public final /* synthetic */ int gmzPK;
        public final /* synthetic */ p676w6.MY3jR vo5p9AUA;
        public final /* synthetic */ C2332MY3jR zYD7SXW6;

        public W7Cnq5(p676w6.MY3jR mY3jR, int i10, C2332MY3jR c2332MY3jR) {
            this.vo5p9AUA = mY3jR;
            this.gmzPK = i10;
            this.zYD7SXW6 = c2332MY3jR;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MY3jR.this.jAM6dcNA(this.vo5p9AUA, 2, this.gmzPK, this.zYD7SXW6);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements View.OnClickListener {
        public final /* synthetic */ int gmzPK;
        public final /* synthetic */ p676w6.MY3jR vo5p9AUA;
        public final /* synthetic */ C2332MY3jR zYD7SXW6;

        public XbU7b(p676w6.MY3jR mY3jR, int i10, C2332MY3jR c2332MY3jR) {
            this.vo5p9AUA = mY3jR;
            this.gmzPK = i10;
            this.zYD7SXW6 = c2332MY3jR;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MY3jR.this.jAM6dcNA(this.vo5p9AUA, 1, this.gmzPK, this.zYD7SXW6);
        }
    }

    public MY3jR(Context context, ArrayList list, FragmentManager fragmentManager, p676w6.RFQ3AA8 adapterListener) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(list, "list");
        Intrinsics.checkParameterIsNotNull(fragmentManager, "fragmentManager");
        Intrinsics.checkParameterIsNotNull(adapterListener, "adapterListener");
        this.vo5p9AUA = context;
        this.gmzPK = list;
        this.zYD7SXW6 = fragmentManager;
        this.xINpNt2d = adapterListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        if (this.gmzPK.size() == 0) {
            this.xINpNt2d.eszJ2B0a(true);
        } else {
            this.xINpNt2d.eszJ2B0a(false);
        }
        return this.gmzPK.size();
    }

    public final ArrayList getList() {
        return this.gmzPK;
    }

    public final void jAM6dcNA(p676w6.MY3jR mY3jR, int i10, int i11, C2332MY3jR c2332MY3jR) {
        p734y6.MY3jR mY3jREszJ2B0a = p734y6.MY3jR.INSTANCE.eszJ2B0a("delete_nb_username", new HicDZW(i11, i10, mY3jR, c2332MY3jR));
        this.njNibPNp = mY3jREszJ2B0a;
        if (mY3jREszJ2B0a != null) {
            mY3jREszJ2B0a.show(this.zYD7SXW6, "delete_nb_username");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: mTWLV, reason: merged with bridge method [inline-methods] */
    public C2332MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkParameterIsNotNull(parent, "parent");
        View view = LayoutInflater.from(parent.getContext()).inflate(p526r6.LNd998w.layout_bank_parent_item, parent, false);
        Intrinsics.checkExpressionValueIsNotNull(view, "view");
        return new C2332MY3jR(this, view);
    }

    public final void q1ORKN(p676w6.MY3jR mY3jR, int i10, C2332MY3jR holder) {
        ArrayList<String> mUserNameList;
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        if (mY3jR != null && (mUserNameList = mY3jR.getMUserNameList()) != null && mUserNameList.size() == 0) {
            this.gmzPK.remove(i10);
            notifyDataSetChanged();
        }
        if (this.gmzPK.size() == 0) {
            this.xINpNt2d.eszJ2B0a(true);
        } else {
            this.xINpNt2d.eszJ2B0a(false);
        }
    }

    public final p676w6.RFQ3AA8 qLLw0g() {
        return this.xINpNt2d;
    }

    public final void rJCQt16(C2332MY3jR c2332MY3jR, p676w6.MY3jR mY3jR, int i10) {
        Boolean boolValueOf = mY3jR != null ? Boolean.valueOf(mY3jR.isSelected()) : null;
        if (boolValueOf == null) {
            Intrinsics.throwNpe();
        }
        int i11 = boolValueOf.booleanValue() ? 0 : 8;
        ArrayList<String> mUserNameList = mY3jR.getMUserNameList();
        Integer numValueOf = mUserNameList != null ? Integer.valueOf(mUserNameList.size()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            LinearLayout linearLayoutMK94T = c2332MY3jR.mK94T();
            if (linearLayoutMK94T != null) {
                linearLayoutMK94T.setVisibility(8);
                return;
            }
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 1) {
            LinearLayout linearLayoutMK94T2 = c2332MY3jR.mK94T();
            if (linearLayoutMK94T2 != null) {
                linearLayoutMK94T2.setVisibility(i11);
            }
            LinearLayout linearLayoutETQUrp = c2332MY3jR.eTQUrp();
            if (linearLayoutETQUrp != null) {
                linearLayoutETQUrp.setVisibility(0);
            }
            TextView textViewFk0tr = c2332MY3jR.fk0tr();
            if (textViewFk0tr != null) {
                ArrayList<String> mUserNameList2 = mY3jR.getMUserNameList();
                textViewFk0tr.setText(mUserNameList2 != null ? mUserNameList2.get(0) : null);
            }
            ImageView imageViewBsO5Vo = c2332MY3jR.bsO5Vo();
            if (imageViewBsO5Vo != null) {
                imageViewBsO5Vo.setOnClickListener(new RFQ3AA8(mY3jR, i10, c2332MY3jR));
            }
            View viewCeTXybVl = c2332MY3jR.ceTXybVl();
            if (viewCeTXybVl != null) {
                viewCeTXybVl.setVisibility(8);
            }
            View viewD3penA = c2332MY3jR.d3penA();
            if (viewD3penA != null) {
                viewD3penA.setVisibility(8);
            }
            LinearLayout linearLayoutNyeBEo = c2332MY3jR.nyeBEo();
            if (linearLayoutNyeBEo != null) {
                linearLayoutNyeBEo.setVisibility(8);
            }
            LinearLayout linearLayoutWtGiK9b = c2332MY3jR.wtGiK9b();
            if (linearLayoutWtGiK9b != null) {
                linearLayoutWtGiK9b.setVisibility(8);
                return;
            }
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 2) {
            LinearLayout linearLayoutMK94T3 = c2332MY3jR.mK94T();
            if (linearLayoutMK94T3 != null) {
                linearLayoutMK94T3.setVisibility(i11);
            }
            LinearLayout linearLayoutETQUrp2 = c2332MY3jR.eTQUrp();
            if (linearLayoutETQUrp2 != null) {
                linearLayoutETQUrp2.setVisibility(0);
            }
            TextView textViewFk0tr2 = c2332MY3jR.fk0tr();
            if (textViewFk0tr2 != null) {
                ArrayList<String> mUserNameList3 = mY3jR.getMUserNameList();
                textViewFk0tr2.setText(mUserNameList3 != null ? mUserNameList3.get(0) : null);
            }
            ImageView imageViewBsO5Vo2 = c2332MY3jR.bsO5Vo();
            if (imageViewBsO5Vo2 != null) {
                imageViewBsO5Vo2.setOnClickListener(new LNd998w(mY3jR, i10, c2332MY3jR));
            }
            View viewCeTXybVl2 = c2332MY3jR.ceTXybVl();
            if (viewCeTXybVl2 != null) {
                viewCeTXybVl2.setVisibility(0);
            }
            LinearLayout linearLayoutNyeBEo2 = c2332MY3jR.nyeBEo();
            if (linearLayoutNyeBEo2 != null) {
                linearLayoutNyeBEo2.setVisibility(0);
            }
            TextView textViewZ3luKc = c2332MY3jR.z3luKc();
            if (textViewZ3luKc != null) {
                ArrayList<String> mUserNameList4 = mY3jR.getMUserNameList();
                textViewZ3luKc.setText(mUserNameList4 != null ? mUserNameList4.get(1) : null);
            }
            ImageView imageViewSMxPLer = c2332MY3jR.sMxPLer();
            if (imageViewSMxPLer != null) {
                imageViewSMxPLer.setOnClickListener(new N1vNRFSd(mY3jR, i10, c2332MY3jR));
            }
            View viewD3penA2 = c2332MY3jR.d3penA();
            if (viewD3penA2 != null) {
                viewD3penA2.setVisibility(8);
            }
            LinearLayout linearLayoutWtGiK9b2 = c2332MY3jR.wtGiK9b();
            if (linearLayoutWtGiK9b2 != null) {
                linearLayoutWtGiK9b2.setVisibility(8);
                return;
            }
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 3) {
            LinearLayout linearLayoutMK94T4 = c2332MY3jR.mK94T();
            if (linearLayoutMK94T4 != null) {
                linearLayoutMK94T4.setVisibility(i11);
            }
            LinearLayout linearLayoutETQUrp3 = c2332MY3jR.eTQUrp();
            if (linearLayoutETQUrp3 != null) {
                linearLayoutETQUrp3.setVisibility(0);
            }
            TextView textViewFk0tr3 = c2332MY3jR.fk0tr();
            if (textViewFk0tr3 != null) {
                ArrayList<String> mUserNameList5 = mY3jR.getMUserNameList();
                textViewFk0tr3.setText(mUserNameList5 != null ? mUserNameList5.get(0) : null);
            }
            ImageView imageViewBsO5Vo3 = c2332MY3jR.bsO5Vo();
            if (imageViewBsO5Vo3 != null) {
                imageViewBsO5Vo3.setOnClickListener(new XbU7b(mY3jR, i10, c2332MY3jR));
            }
            View viewCeTXybVl3 = c2332MY3jR.ceTXybVl();
            if (viewCeTXybVl3 != null) {
                viewCeTXybVl3.setVisibility(0);
            }
            LinearLayout linearLayoutNyeBEo3 = c2332MY3jR.nyeBEo();
            if (linearLayoutNyeBEo3 != null) {
                linearLayoutNyeBEo3.setVisibility(0);
            }
            TextView textViewZ3luKc2 = c2332MY3jR.z3luKc();
            if (textViewZ3luKc2 != null) {
                ArrayList<String> mUserNameList6 = mY3jR.getMUserNameList();
                textViewZ3luKc2.setText(mUserNameList6 != null ? mUserNameList6.get(1) : null);
            }
            ImageView imageViewSMxPLer2 = c2332MY3jR.sMxPLer();
            if (imageViewSMxPLer2 != null) {
                imageViewSMxPLer2.setOnClickListener(new W7Cnq5(mY3jR, i10, c2332MY3jR));
            }
            View viewD3penA3 = c2332MY3jR.d3penA();
            if (viewD3penA3 != null) {
                viewD3penA3.setVisibility(0);
            }
            LinearLayout linearLayoutWtGiK9b3 = c2332MY3jR.wtGiK9b();
            if (linearLayoutWtGiK9b3 != null) {
                linearLayoutWtGiK9b3.setVisibility(0);
            }
            TextView textViewEgsKh = c2332MY3jR.egsKh();
            if (textViewEgsKh != null) {
                ArrayList<String> mUserNameList7 = mY3jR.getMUserNameList();
                textViewEgsKh.setText(mUserNameList7 != null ? mUserNameList7.get(2) : null);
            }
            ImageView imageViewC1pvtY = c2332MY3jR.c1pvtY();
            if (imageViewC1pvtY != null) {
                imageViewC1pvtY.setOnClickListener(new GU39Hcg(mY3jR, i10, c2332MY3jR));
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(C2332MY3jR holder, int i10) {
        ArrayList<String> mUserNameList;
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        p676w6.MY3jR mY3jR = (p676w6.MY3jR) this.gmzPK.get(i10);
        TextView textViewJdF33N = holder.jdF33N();
        if (textViewJdF33N != null) {
            textViewJdF33N.setText(this.vo5p9AUA.getString(p526r6.N1vNRFSd.bank_name_text, mY3jR != null ? mY3jR.getMBankName() : null, (mY3jR == null || (mUserNameList = mY3jR.getMUserNameList()) == null) ? null : Integer.valueOf(mUserNameList.size())));
        }
        VVpVRy.MY3jR.C1237MY3jR c1237MY3jRBJd1xA = VVpVRy.dhljW.eszJ2B0a(this.vo5p9AUA).pIeOLUO0(mY3jR != null ? mY3jR.getMBankLogoUrl() : null).bJd1xA("Payment Gateway", MY3jR.class.getSimpleName());
        Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(this.vo5p9AUA, p526r6.AAnYcst.img_no_active_subscriptions);
        if (drawableOsx7Pl0E == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(drawableOsx7Pl0E, "ContextCompat.getDrawabl…o_active_subscriptions)!!");
        VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRBJd1xA.zPJpxWz(drawableOsx7Pl0E), holder.n84TFkA9(), null, 2, null);
        if (mY3jR == null || !mY3jR.isSelected()) {
            ImageView imageViewEImdmIyv = holder.eImdmIyv();
            if (imageViewEImdmIyv != null) {
                imageViewEImdmIyv.setImageResource(p526r6.AAnYcst.ic_arrow_down_24px);
            }
        } else {
            ImageView imageViewEImdmIyv2 = holder.eImdmIyv();
            if (imageViewEImdmIyv2 != null) {
                imageViewEImdmIyv2.setImageResource(p526r6.AAnYcst.ic_arrow_up_24px);
            }
        }
        ImageView imageViewEImdmIyv3 = holder.eImdmIyv();
        if (imageViewEImdmIyv3 != null) {
            imageViewEImdmIyv3.setOnClickListener(new AAnYcst(mY3jR, holder));
        }
        rJCQt16(holder, mY3jR, i10);
    }
}
