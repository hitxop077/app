package p571sm;

import Mp.GU39Hcg;
import Mp.LNd998w;
import Mp.W7Cnq5;
import Mp.XbU7b;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.utility.imagelib.VVpVRy;
import fc6oya3h.RFQ3AA8;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class JQAVH extends RecyclerView.GU39Hcg {
    public final ArrayList njNibPNp;
    public Handler vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final /* synthetic */ JQAVH gmzPK;
        public ImageView njNibPNp;
        public TextView vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(JQAVH jqavh, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.gmzPK = jqavh;
            View viewFindViewById = view.findViewById(W7Cnq5.refreeImage);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.njNibPNp = (ImageView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(W7Cnq5.imageText);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.vo5p9AUA = (TextView) viewFindViewById2;
        }

        public final TextView bsO5Vo() {
            return this.vo5p9AUA;
        }

        public final ImageView n84TFkA9() {
            return this.njNibPNp;
        }
    }

    public JQAVH(ArrayList mReferContactList) {
        Intrinsics.checkNotNullParameter(mReferContactList, "mReferContactList");
        this.njNibPNp = mReferContactList;
        this.vo5p9AUA = new Handler(Looper.getMainLooper());
    }

    private final void qLLw0g(RecyclerView.GMtmhHQ gMtmhHQ, int i10) {
        if (gMtmhHQ instanceof MY3jR) {
            Object obj = this.njNibPNp.get(i10);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            net.one97.paytm.referral.model.W7Cnq5 w7Cnq5 = (net.one97.paytm.referral.model.W7Cnq5) obj;
            String strRtsRj = w7Cnq5.rtsRj();
            if (strRtsRj != null && !StringsKt.isBlank(strRtsRj)) {
                MY3jR mY3jR = (MY3jR) gMtmhHQ;
                mY3jR.bsO5Vo().setVisibility(8);
                VVpVRy.MY3jR mY3jR2 = VVpVRy.dhljW;
                Context context = gMtmhHQ.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR2.eszJ2B0a(context), w7Cnq5.rtsRj(), null, 2, null).aB0u11(Integer.valueOf(XbU7b.ic_referral_referee_no_image)).osx7Pl0E().gbFHS2(mY3jR.n84TFkA9(), new AAnYcst(gMtmhHQ, w7Cnq5, this));
                return;
            }
            MY3jR mY3jR3 = (MY3jR) gMtmhHQ;
            mY3jR3.n84TFkA9().setImageDrawable(null);
            mY3jR3.bsO5Vo().setVisibility(0);
            mY3jR3.bsO5Vo().setText(w7Cnq5.uTIfLNK0());
            String strUTIfLNK0 = w7Cnq5.uTIfLNK0();
            if (strUTIfLNK0 == null || StringsKt.isBlank(strUTIfLNK0)) {
                VVpVRy.MY3jR mY3jR4 = VVpVRy.dhljW;
                Context context2 = mY3jR3.bsO5Vo().getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a = mY3jR4.eszJ2B0a(context2);
                int i11 = XbU7b.ic_referral_referee_no_image;
                VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a, Integer.valueOf(i11), null, 2, null).aB0u11(Integer.valueOf(i11)), mY3jR3.n84TFkA9(), null, 2, null);
            }
            q1ORKN(w7Cnq5, mY3jR3);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.njNibPNp.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        qLLw0g(holder, i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(GU39Hcg.item_friend_suggestion_row, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new MY3jR(this, viewInflate);
    }

    public final void q1ORKN(net.one97.paytm.referral.model.W7Cnq5 w7Cnq5, MY3jR mY3jR) {
        try {
            mY3jR.n84TFkA9().setBackgroundColor(w7Cnq5.zDWsfFRp());
            mY3jR.bsO5Vo().setTextColor(w7Cnq5.uYRSwDm());
        } catch (Exception unused) {
            mY3jR.n84TFkA9().setBackgroundColor(RFQ3AA8.eLbhX59K(mY3jR.bsO5Vo().getContext(), LNd998w.color_51768d));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements B7.RFQ3AA8 {
        public final /* synthetic */ net.one97.paytm.referral.model.W7Cnq5 aXYSYCVY;
        public final /* synthetic */ JQAVH eLbhX59K;
        public final /* synthetic */ RecyclerView.GMtmhHQ eszJ2B0a;

        public AAnYcst(RecyclerView.GMtmhHQ gMtmhHQ, net.one97.paytm.referral.model.W7Cnq5 w7Cnq5, JQAVH jqavh) {
            this.eszJ2B0a = gMtmhHQ;
            this.aXYSYCVY = w7Cnq5;
            this.eLbhX59K = jqavh;
        }

        public static final void aXYSYCVY(RecyclerView.GMtmhHQ gMtmhHQ) {
            VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
            MY3jR mY3jR2 = (MY3jR) gMtmhHQ;
            Context context = mY3jR2.bsO5Vo().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a = mY3jR.eszJ2B0a(context);
            int i10 = XbU7b.ic_referral_referee_no_image;
            VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a, Integer.valueOf(i10), null, 2, null).aB0u11(Integer.valueOf(i10)), mY3jR2.n84TFkA9(), null, 2, null);
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            ((MY3jR) this.eszJ2B0a).n84TFkA9().setImageDrawable(null);
            ((MY3jR) this.eszJ2B0a).bsO5Vo().setVisibility(0);
            ((MY3jR) this.eszJ2B0a).bsO5Vo().setText(this.aXYSYCVY.uTIfLNK0());
            this.eLbhX59K.q1ORKN(this.aXYSYCVY, (MY3jR) this.eszJ2B0a);
            String strUTIfLNK0 = this.aXYSYCVY.uTIfLNK0();
            if (strUTIfLNK0 == null || StringsKt.isBlank(strUTIfLNK0)) {
                Handler handler = this.eLbhX59K.vo5p9AUA;
                final RecyclerView.GMtmhHQ gMtmhHQ = this.eszJ2B0a;
                handler.post(new Runnable() { // from class: sm.Lx1jI
                    @Override // java.lang.Runnable
                    public final void run() {
                        JQAVH.AAnYcst.aXYSYCVY(gMtmhHQ);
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
