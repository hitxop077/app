package p571sm;

import Mp.GU39Hcg;
import Mp.XbU7b;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import n6gcj6.sMYe.vCeOCsg;
import net.one97.paytm.referral.model.Lx1jI;
import net.one97.paytm.referral.viewmodel.ContactReferralViewModel;
import net.one97.paytm.vipcashback.utils.CommonMethods;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class W7Cnq5 extends RecyclerView.GU39Hcg {
    public Handler fdmP9GD;
    public Function3 gmzPK;
    public final ContactReferralViewModel njNibPNp;
    public final Lx1jI vo5p9AUA;
    public final ArrayList xINpNt2d;
    public boolean zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends RecyclerView.GMtmhHQ {
        public final /* synthetic */ W7Cnq5 bBHqyf;
        public Drawable ca3iT;
        public AppCompatTextView dNE3s;
        public View fdmP9GD;
        public ImageView gmzPK;
        public AppCompatImageButton i2VlO;
        public TextView njNibPNp;
        public TextView pz7TsV;
        public TextView vo5p9AUA;
        public ConstraintLayout vskcqLTQ;
        public AppCompatImageButton xINpNt2d;
        public TextView zYD7SXW6;
        public Drawable zigsCJW;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(W7Cnq5 w7Cnq5, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.bBHqyf = w7Cnq5;
            View viewFindViewById = view.findViewById(Mp.W7Cnq5.contact_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.njNibPNp = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(Mp.W7Cnq5.winningDetail);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.vo5p9AUA = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(Mp.W7Cnq5.iv_profile);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.gmzPK = (ImageView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(Mp.W7Cnq5.image_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.zYD7SXW6 = (TextView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(Mp.W7Cnq5.whatsapp_invite_button);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.xINpNt2d = (AppCompatImageButton) viewFindViewById5;
            View viewFindViewById6 = view.findViewById(Mp.W7Cnq5.line);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.fdmP9GD = viewFindViewById6;
            View viewFindViewById7 = view.findViewById(Mp.W7Cnq5.rootViewContactRow);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.vskcqLTQ = (ConstraintLayout) viewFindViewById7;
            View viewFindViewById8 = view.findViewById(Mp.W7Cnq5.tvReferralGratificationText);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
            this.pz7TsV = (TextView) viewFindViewById8;
            View viewFindViewById9 = view.findViewById(Mp.W7Cnq5.comTagSeparator);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
            this.dNE3s = (AppCompatTextView) viewFindViewById9;
            View viewFindViewById10 = view.findViewById(Mp.W7Cnq5.sms_invite_button);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
            this.i2VlO = (AppCompatImageButton) viewFindViewById10;
            this.zigsCJW = fc6oya3h.RFQ3AA8.osx7Pl0E(view.getContext(), XbU7b.whatsapp);
            this.ca3iT = fc6oya3h.RFQ3AA8.osx7Pl0E(view.getContext(), XbU7b.chat);
        }

        public final Drawable bsO5Vo() {
            return this.ca3iT;
        }

        public final ImageView c1pvtY() {
            return this.gmzPK;
        }

        public final TextView eImdmIyv() {
            return this.njNibPNp;
        }

        public final TextView eTQUrp() {
            return this.pz7TsV;
        }

        public final AppCompatImageButton fk0tr() {
            return this.i2VlO;
        }

        public final ConstraintLayout jdF33N() {
            return this.vskcqLTQ;
        }

        public final TextView mK94T() {
            return this.vo5p9AUA;
        }

        public final View n84TFkA9() {
            return this.fdmP9GD;
        }

        public final TextView nyeBEo() {
            return this.zYD7SXW6;
        }

        public final AppCompatTextView sMxPLer() {
            return this.dNE3s;
        }

        public final AppCompatImageButton wtGiK9b() {
            return this.xINpNt2d;
        }

        public final Drawable z3luKc() {
            return this.zigsCJW;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class LNd998w extends RecyclerView.GMtmhHQ {
        public CardView njNibPNp;
        public final /* synthetic */ W7Cnq5 vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(W7Cnq5 w7Cnq5, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.vo5p9AUA = w7Cnq5;
            View viewFindViewById = view.findViewById(Mp.W7Cnq5.cardFriendSuggestions);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.njNibPNp = (CardView) viewFindViewById;
        }

        public final CardView n84TFkA9() {
            return this.njNibPNp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public LottieAnimationView njNibPNp;
        public final /* synthetic */ W7Cnq5 vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(W7Cnq5 w7Cnq5, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.vo5p9AUA = w7Cnq5;
            View viewFindViewById = view.findViewById(Mp.W7Cnq5.listContactLoader);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.njNibPNp = (LottieAnimationView) viewFindViewById;
        }

        public final LottieAnimationView n84TFkA9() {
            return this.njNibPNp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 extends RecyclerView.GMtmhHQ {
        public final AppCompatImageButton fdmP9GD;
        public final CardView gmzPK;
        public final AppCompatImageButton njNibPNp;
        public final AppCompatTextView vo5p9AUA;
        public final /* synthetic */ W7Cnq5 vskcqLTQ;
        public final TextView xINpNt2d;
        public final AppCompatImageView zYD7SXW6;

        public final TextView bsO5Vo() {
            return this.xINpNt2d;
        }

        public final AppCompatImageView c1pvtY() {
            return this.zYD7SXW6;
        }

        public final AppCompatImageButton eImdmIyv() {
            return this.njNibPNp;
        }

        public final AppCompatImageButton mK94T() {
            return this.fdmP9GD;
        }

        public final CardView n84TFkA9() {
            return this.gmzPK;
        }

        public final AppCompatTextView sMxPLer() {
            return this.vo5p9AUA;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(W7Cnq5 w7Cnq5, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.vskcqLTQ = w7Cnq5;
            View viewFindViewById = view.findViewById(Mp.W7Cnq5.sms_invite_button);
            String str = vCeOCsg.Kgivgg;
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, str);
            this.njNibPNp = (AppCompatImageButton) viewFindViewById;
            View viewFindViewById2 = view.findViewById(Mp.W7Cnq5.contact_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, str);
            this.vo5p9AUA = (AppCompatTextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(Mp.W7Cnq5.card_view_contact);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, str);
            this.gmzPK = (CardView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(Mp.W7Cnq5.iv_profile);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, str);
            this.zYD7SXW6 = (AppCompatImageView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(Mp.W7Cnq5.contact_error);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, str);
            this.xINpNt2d = (TextView) viewFindViewById5;
            View viewFindViewById6 = view.findViewById(Mp.W7Cnq5.whatsapp_invite_button);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, str);
            this.fdmP9GD = (AppCompatImageButton) viewFindViewById6;
        }
    }

    public W7Cnq5(ContactReferralViewModel contactReferralViewModel, Lx1jI progressContactData, Function3 getEvent, boolean z10) {
        Intrinsics.checkNotNullParameter(contactReferralViewModel, "contactReferralViewModel");
        Intrinsics.checkNotNullParameter(progressContactData, "progressContactData");
        Intrinsics.checkNotNullParameter(getEvent, "getEvent");
        this.njNibPNp = contactReferralViewModel;
        this.vo5p9AUA = progressContactData;
        this.gmzPK = getEvent;
        this.zYD7SXW6 = z10;
        ArrayList arrayListEszJ2B0a = progressContactData.eszJ2B0a();
        Intrinsics.checkNotNullExpressionValue(arrayListEszJ2B0a, "getContactDataList(...)");
        this.xINpNt2d = arrayListEszJ2B0a;
        this.fdmP9GD = new Handler(Looper.getMainLooper());
    }

    public static final void ceTXybVl(RFQ3AA8 rfq3aa8, W7Cnq5 w7Cnq5, int i10, boolean z10, View view) {
        CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
        View itemView = rfq3aa8.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        companion.jdF33N(itemView);
        w7Cnq5.aNB31q(i10, HicDZW.eLbhX59K(w7Cnq5.zYD7SXW6), "", z10);
    }

    public static final void eImdmIyv(AAnYcst aAnYcst, W7Cnq5 w7Cnq5, int i10, net.one97.paytm.referral.model.W7Cnq5 w7Cnq6, View view) {
        CommonMethods.eszJ2B0a.jdF33N(aAnYcst.jdF33N());
        w7Cnq5.gmzPK.invoke(Integer.valueOf(i10), Integer.valueOf(HicDZW.aXYSYCVY(w7Cnq5.zYD7SXW6, w7Cnq6.q1ORKN())), "");
    }

    public static final void egsKh(RFQ3AA8 rfq3aa8, W7Cnq5 w7Cnq5, int i10, boolean z10, View view) {
        CommonMethods.eszJ2B0a.jdF33N(rfq3aa8.eImdmIyv());
        w7Cnq5.aNB31q(i10, 111, "", z10);
    }

    public static final void mK94T(AAnYcst aAnYcst, W7Cnq5 w7Cnq5, int i10, net.one97.paytm.referral.model.W7Cnq5 w7Cnq6, View view) {
        CommonMethods.eszJ2B0a.jdF33N(aAnYcst.wtGiK9b());
        w7Cnq5.gmzPK.invoke(Integer.valueOf(i10), Integer.valueOf(HicDZW.eszJ2B0a(w7Cnq5.zYD7SXW6, w7Cnq6.q1ORKN())), "");
    }

    public static final void sgXstV(W7Cnq5 w7Cnq5, int i10, View view) {
        w7Cnq5.gmzPK.invoke(Integer.valueOf(i10), 124, "");
    }

    public static final void z3luKc(RFQ3AA8 rfq3aa8, W7Cnq5 w7Cnq5, int i10, boolean z10, View view) {
        CommonMethods.eszJ2B0a.jdF33N(rfq3aa8.mK94T());
        w7Cnq5.aNB31q(i10, 108, "", z10);
    }

    public final void aNB31q(int i10, int i11, String str, boolean z10) {
        if (z10) {
            this.gmzPK.invoke(Integer.valueOf(i10), Integer.valueOf(i11), str);
        }
    }

    public final void bsO5Vo(RFQ3AA8 rfq3aa8, boolean z10) {
        if (z10) {
            AppCompatImageButton appCompatImageButtonMK94T = rfq3aa8.mK94T();
            Yc.XbU7b xbU7b = Yc.XbU7b.eszJ2B0a;
            AppCompatImageButton appCompatImageButtonMK94T2 = rfq3aa8.mK94T();
            int i10 = Mp.RFQ3AA8.iconNeutralStrong;
            appCompatImageButtonMK94T.setColorFilter(xbU7b.eLbhX59K(appCompatImageButtonMK94T2, i10));
            rfq3aa8.eImdmIyv().setColorFilter(xbU7b.eLbhX59K(rfq3aa8.eImdmIyv(), i10));
            rfq3aa8.mK94T().setVisibility(0);
            rfq3aa8.eImdmIyv().setVisibility(0);
        } else {
            rfq3aa8.mK94T().setVisibility(8);
            rfq3aa8.eImdmIyv().setVisibility(8);
        }
        if (this.zYD7SXW6) {
            return;
        }
        rfq3aa8.mK94T().setVisibility(8);
    }

    public final void c1pvtY(final AAnYcst aAnYcst, final int i10, final net.one97.paytm.referral.model.W7Cnq5 w7Cnq5) {
        aAnYcst.jdF33N().setOnClickListener(new View.OnClickListener() { // from class: sm.N1vNRFSd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                W7Cnq5.eImdmIyv(aAnYcst, this, i10, w7Cnq5, view);
            }
        });
        aAnYcst.wtGiK9b().setOnClickListener(new View.OnClickListener() { // from class: sm.XbU7b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                W7Cnq5.mK94T(aAnYcst, this, i10, w7Cnq5, view);
            }
        });
    }

    public final void d3penA(RFQ3AA8 rfq3aa8, int i10) {
        rfq3aa8.eImdmIyv().setColorFilter(Yc.XbU7b.eszJ2B0a.eLbhX59K(rfq3aa8.eImdmIyv(), Mp.RFQ3AA8.iconNeutralStrong));
        Object obj = this.xINpNt2d.get(i10);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        net.one97.paytm.referral.model.W7Cnq5 w7Cnq5 = (net.one97.paytm.referral.model.W7Cnq5) obj;
        n84TFkA9(rfq3aa8, w7Cnq5);
        ContactReferralViewModel contactReferralViewModel = this.njNibPNp;
        String strJAM6dcNA = w7Cnq5.jAM6dcNA();
        Intrinsics.checkNotNullExpressionValue(strJAM6dcNA, "getNumber(...)");
        sMxPLer(rfq3aa8, contactReferralViewModel.mHsPVeZ1(strJAM6dcNA));
        ContactReferralViewModel contactReferralViewModel2 = this.njNibPNp;
        String strJAM6dcNA2 = w7Cnq5.jAM6dcNA();
        Intrinsics.checkNotNullExpressionValue(strJAM6dcNA2, "getNumber(...)");
        boolean zBJqVw = contactReferralViewModel2.bJqVw(strJAM6dcNA2);
        bsO5Vo(rfq3aa8, zBJqVw);
        fk0tr(rfq3aa8, i10, zBJqVw);
    }

    public final void eTQUrp(AAnYcst aAnYcst, net.one97.paytm.referral.model.W7Cnq5 w7Cnq5) {
        String strOsx7Pl0E = w7Cnq5.osx7Pl0E();
        if (strOsx7Pl0E == null || StringsKt.isBlank(strOsx7Pl0E)) {
            aAnYcst.eTQUrp().setVisibility(8);
            return;
        }
        aAnYcst.eTQUrp().setVisibility(0);
        String strBsO5Vo = w7Cnq5.bsO5Vo();
        if (strBsO5Vo == null || StringsKt.isBlank(strBsO5Vo)) {
            aAnYcst.sMxPLer().setVisibility(8);
        } else {
            aAnYcst.sMxPLer().setVisibility(0);
        }
        aAnYcst.eTQUrp().setTextColor(w7Cnq5.sMxPLer());
        TextView textViewETQUrp = aAnYcst.eTQUrp();
        int iEszJ2B0a = w7Cnq5.eszJ2B0a();
        int iDUI84 = w7Cnq5.dUI84();
        String strOsx7Pl0E2 = w7Cnq5.osx7Pl0E();
        if (strOsx7Pl0E2 == null) {
            strOsx7Pl0E2 = "";
        }
        fIz14cTt(textViewETQUrp, iEszJ2B0a, iDUI84, strOsx7Pl0E2);
    }

    public final void f4bPf(RecyclerView.GMtmhHQ gMtmhHQ, int i10) {
        if (gMtmhHQ instanceof AAnYcst) {
            gA0EO((AAnYcst) gMtmhHQ, i10);
            return;
        }
        if (gMtmhHQ instanceof RFQ3AA8) {
            d3penA((RFQ3AA8) gMtmhHQ, i10);
        } else if (gMtmhHQ instanceof MY3jR) {
            ydGaB1bU((MY3jR) gMtmhHQ);
        } else if (gMtmhHQ instanceof LNd998w) {
            myMyVU((LNd998w) gMtmhHQ, i10);
        }
    }

    public final void fIz14cTt(TextView textView, int i10, int i11, String str) {
        if (i10 == i11) {
            textView.setText(str);
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(fc6oya3h.RFQ3AA8.eLbhX59K(textView.getContext(), Mp.LNd998w.color_00B8F5)), i10, i11, 33);
        textView.setText(spannableString);
    }

    public final void fk0tr(final RFQ3AA8 rfq3aa8, final int i10, final boolean z10) {
        rfq3aa8.mK94T().setOnClickListener(new View.OnClickListener() { // from class: sm.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                W7Cnq5.z3luKc(rfq3aa8, this, i10, z10, view);
            }
        });
        rfq3aa8.eImdmIyv().setOnClickListener(new View.OnClickListener() { // from class: sm.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                W7Cnq5.egsKh(rfq3aa8, this, i10, z10, view);
            }
        });
        net.one97.paytm.vipcashback.utils.MY3jR mY3jR = net.one97.paytm.vipcashback.utils.MY3jR.eszJ2B0a;
        View itemView = rfq3aa8.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        mY3jR.eszJ2B0a(itemView);
        rfq3aa8.itemView.setOnClickListener(new View.OnClickListener() { // from class: sm.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                W7Cnq5.ceTXybVl(rfq3aa8, this, i10, z10, view);
            }
        });
    }

    public final void gA0EO(AAnYcst aAnYcst, int i10) {
        Object obj = this.xINpNt2d.get(i10);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        net.one97.paytm.referral.model.W7Cnq5 w7Cnq5 = (net.one97.paytm.referral.model.W7Cnq5) obj;
        oyaOvpOs(aAnYcst);
        wtGiK9b(aAnYcst, w7Cnq5);
        eTQUrp(aAnYcst, w7Cnq5);
        jdF33N(aAnYcst, w7Cnq5);
        nyeBEo(aAnYcst, w7Cnq5);
        c1pvtY(aAnYcst, i10, w7Cnq5);
        rtsRj(aAnYcst, i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        int size = this.xINpNt2d.size();
        return this.vo5p9AUA.aXYSYCVY() != 100 ? size + 1 : size;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        net.one97.paytm.referral.model.W7Cnq5 w7Cnq5;
        if (this.vo5p9AUA.aXYSYCVY() != 100 && i10 == this.xINpNt2d.size()) {
            return 5;
        }
        if (i10 == 6 && (w7Cnq5 = (net.one97.paytm.referral.model.W7Cnq5) CollectionsKt.getOrNull(this.xINpNt2d, 6)) != null && w7Cnq5.n84TFkA9() == 125) {
            return 7;
        }
        return !this.njNibPNp.getIsCustomContact() ? 4 : 6;
    }

    public final void jdF33N(AAnYcst aAnYcst, net.one97.paytm.referral.model.W7Cnq5 w7Cnq5) {
        String strRtsRj = w7Cnq5.rtsRj();
        if (strRtsRj != null && !StringsKt.isBlank(strRtsRj)) {
            aAnYcst.nyeBEo().setVisibility(8);
            VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
            Context context = aAnYcst.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), w7Cnq5.rtsRj(), null, 2, null).aB0u11(Integer.valueOf(XbU7b.ic_referral_referee_no_image)).osx7Pl0E().gbFHS2(aAnYcst.c1pvtY(), new N1vNRFSd(aAnYcst, w7Cnq5, this));
            return;
        }
        aAnYcst.c1pvtY().setImageDrawable(null);
        aAnYcst.nyeBEo().setVisibility(0);
        aAnYcst.nyeBEo().setText(w7Cnq5.uTIfLNK0());
        String strUTIfLNK0 = w7Cnq5.uTIfLNK0();
        if (strUTIfLNK0 == null || StringsKt.isBlank(strUTIfLNK0)) {
            VVpVRy.MY3jR mY3jR2 = VVpVRy.dhljW;
            Context context2 = aAnYcst.nyeBEo().getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR2.eszJ2B0a(context2), Integer.valueOf(XbU7b.ic_referral_referee_no_image), null, 2, null), aAnYcst.c1pvtY(), null, 2, null);
        }
        sVizei(w7Cnq5, aAnYcst);
    }

    public final void myMyVU(LNd998w lNd998w, final int i10) {
        lNd998w.n84TFkA9().setOnClickListener(new View.OnClickListener() { // from class: sm.LNd998w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                W7Cnq5.sgXstV(this.njNibPNp, i10, view);
            }
        });
    }

    public final void n84TFkA9(RFQ3AA8 rfq3aa8, net.one97.paytm.referral.model.W7Cnq5 w7Cnq5) {
        rfq3aa8.sMxPLer().setText(w7Cnq5.rJCQt16());
        rfq3aa8.n84TFkA9().setCardBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(rfq3aa8.n84TFkA9().getContext(), Mp.LNd998w.color_56CCDE));
        rfq3aa8.c1pvtY().setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(rfq3aa8.c1pvtY().getContext(), XbU7b.ic_referral_referee_no_image));
    }

    public final void nyeBEo(AAnYcst aAnYcst, net.one97.paytm.referral.model.W7Cnq5 w7Cnq5) {
        aAnYcst.wtGiK9b().setColorFilter(Yc.XbU7b.eszJ2B0a.eLbhX59K(aAnYcst.wtGiK9b(), Mp.RFQ3AA8.iconNeutralStrong));
        if (this.zYD7SXW6 && w7Cnq5.q1ORKN() == 1) {
            aAnYcst.wtGiK9b().setImageDrawable(aAnYcst.z3luKc());
        } else {
            aAnYcst.wtGiK9b().setImageDrawable(aAnYcst.bsO5Vo());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        f4bPf(holder, i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (i10 == 4) {
            View viewInflate = layoutInflaterFrom.inflate(GU39Hcg.item_contact_referral_row, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new AAnYcst(this, viewInflate);
        }
        if (i10 == 6) {
            View viewInflate2 = layoutInflaterFrom.inflate(GU39Hcg.item_contact_referral_row, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate2, "inflate(...)");
            return new RFQ3AA8(this, viewInflate2);
        }
        if (i10 != 7) {
            View viewInflate3 = layoutInflaterFrom.inflate(GU39Hcg.item_contact_referral_loader, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate3, "inflate(...)");
            return new MY3jR(this, viewInflate3);
        }
        View viewInflate4 = layoutInflaterFrom.inflate(GU39Hcg.item_friend_suggestion, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate4, "inflate(...)");
        return new LNd998w(this, viewInflate4);
    }

    public final void oyaOvpOs(AAnYcst aAnYcst) {
        AppCompatImageButton appCompatImageButtonFk0tr = aAnYcst.fk0tr();
        Yc.XbU7b xbU7b = Yc.XbU7b.eszJ2B0a;
        appCompatImageButtonFk0tr.setColorFilter(xbU7b.eLbhX59K(appCompatImageButtonFk0tr, Mp.RFQ3AA8.iconNeutralStrong));
        aAnYcst.eImdmIyv().setTextColor(xbU7b.eLbhX59K(aAnYcst.eImdmIyv(), Mp.RFQ3AA8.textNeutralStrong));
        TextView textViewMK94T = aAnYcst.mK94T();
        TextView textViewEImdmIyv = aAnYcst.eImdmIyv();
        int i10 = Mp.RFQ3AA8.textNeutralMedium;
        textViewMK94T.setTextColor(xbU7b.eLbhX59K(textViewEImdmIyv, i10));
        aAnYcst.sMxPLer().setTextColor(xbU7b.eLbhX59K(aAnYcst.eImdmIyv(), i10));
        aAnYcst.n84TFkA9().setBackgroundColor(xbU7b.eLbhX59K(aAnYcst.eImdmIyv(), Mp.RFQ3AA8.borderNeutralWeak));
    }

    public final void rtsRj(AAnYcst aAnYcst, int i10) {
        net.one97.paytm.referral.model.W7Cnq5 w7Cnq5 = (net.one97.paytm.referral.model.W7Cnq5) CollectionsKt.getOrNull(this.xINpNt2d, 6);
        aAnYcst.n84TFkA9().setVisibility(HicDZW.zDWsfFRp(i10, this.xINpNt2d.size(), w7Cnq5 != null && w7Cnq5.n84TFkA9() == 125) ? 4 : 0);
    }

    public final void sMxPLer(RFQ3AA8 rfq3aa8, boolean z10) {
        if (z10) {
            rfq3aa8.bsO5Vo().setVisibility(8);
            ViewGroup.LayoutParams layoutParams = rfq3aa8.sMxPLer().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = 0;
            layoutParams2.rjljd6i = rfq3aa8.n84TFkA9().getId();
            layoutParams2.q1ORKN = rfq3aa8.n84TFkA9().getId();
            rfq3aa8.sMxPLer().setLayoutParams(layoutParams2);
            return;
        }
        ViewGroup.LayoutParams layoutParams3 = rfq3aa8.sMxPLer().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
        layoutParams4.rjljd6i = rfq3aa8.n84TFkA9().getId();
        ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin = (int) rfq3aa8.bsO5Vo().getContext().getResources().getDimension(Mp.N1vNRFSd.dimen_4dp);
        layoutParams4.q1ORKN = -1;
        rfq3aa8.sMxPLer().setLayoutParams(layoutParams4);
        rfq3aa8.bsO5Vo().setVisibility(0);
    }

    public final void sVizei(net.one97.paytm.referral.model.W7Cnq5 w7Cnq5, AAnYcst aAnYcst) {
        try {
            aAnYcst.c1pvtY().setBackgroundColor(w7Cnq5.zDWsfFRp());
            aAnYcst.nyeBEo().setTextColor(w7Cnq5.uYRSwDm());
        } catch (Exception unused) {
            aAnYcst.c1pvtY().setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(aAnYcst.nyeBEo().getContext(), Mp.LNd998w.color_51768d));
        }
    }

    public final void wtGiK9b(AAnYcst aAnYcst, net.one97.paytm.referral.model.W7Cnq5 w7Cnq5) {
        TextView textViewEImdmIyv = aAnYcst.eImdmIyv();
        int iELbhX59K = w7Cnq5.eLbhX59K();
        int iRjljd6i = w7Cnq5.rjljd6i();
        String strRJCQt16 = w7Cnq5.rJCQt16();
        Intrinsics.checkNotNullExpressionValue(strRJCQt16, "getName(...)");
        fIz14cTt(textViewEImdmIyv, iELbhX59K, iRjljd6i, strRJCQt16);
        TextView textViewMK94T = aAnYcst.mK94T();
        int iAXYSYCVY = w7Cnq5.aXYSYCVY();
        int iOZ7qYn = w7Cnq5.oZ7qYn();
        String strBsO5Vo = w7Cnq5.bsO5Vo();
        Intrinsics.checkNotNullExpressionValue(strBsO5Vo, "getSanitizedNumber(...)");
        fIz14cTt(textViewMK94T, iAXYSYCVY, iOZ7qYn, strBsO5Vo);
    }

    public final void ydGaB1bU(MY3jR mY3jR) {
        net.one97.paytm.common.widgets.MY3jR.eszJ2B0a(mY3jR.n84TFkA9());
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements B7.RFQ3AA8 {
        public final /* synthetic */ net.one97.paytm.referral.model.W7Cnq5 aXYSYCVY;
        public final /* synthetic */ W7Cnq5 eLbhX59K;
        public final /* synthetic */ AAnYcst eszJ2B0a;

        public N1vNRFSd(AAnYcst aAnYcst, net.one97.paytm.referral.model.W7Cnq5 w7Cnq5, W7Cnq5 w7Cnq6) {
            this.eszJ2B0a = aAnYcst;
            this.aXYSYCVY = w7Cnq5;
            this.eLbhX59K = w7Cnq6;
        }

        public static final void aXYSYCVY(AAnYcst aAnYcst) {
            VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
            Context context = aAnYcst.nyeBEo().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a = mY3jR.eszJ2B0a(context);
            int i10 = XbU7b.ic_referral_referee_no_image;
            VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a, Integer.valueOf(i10), null, 2, null).aB0u11(Integer.valueOf(i10)), aAnYcst.c1pvtY(), null, 2, null);
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            this.eszJ2B0a.c1pvtY().setImageDrawable(null);
            this.eszJ2B0a.nyeBEo().setVisibility(0);
            this.eszJ2B0a.nyeBEo().setText(this.aXYSYCVY.uTIfLNK0());
            this.eLbhX59K.sVizei(this.aXYSYCVY, this.eszJ2B0a);
            String strUTIfLNK0 = this.aXYSYCVY.uTIfLNK0();
            if (strUTIfLNK0 == null || StringsKt.isBlank(strUTIfLNK0)) {
                Handler handler = this.eLbhX59K.fdmP9GD;
                final AAnYcst aAnYcst = this.eszJ2B0a;
                handler.post(new Runnable() { // from class: sm.GU39Hcg
                    @Override // java.lang.Runnable
                    public final void run() {
                        W7Cnq5.N1vNRFSd.aXYSYCVY(aAnYcst);
                    }
                });
            }
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
        }
    }
}
