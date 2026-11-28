package net.one97.paytm.passbook.uthlisting.ui.viewholder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AXWzg4r extends RecyclerView.GMtmhHQ {
    public static final MY3jR fdmP9GD = new MY3jR(null);
    public static final int vskcqLTQ = 8;
    public TextView gmzPK;
    public final View njNibPNp;
    public final p418ni.MY3jR.InterfaceC2132MY3jR vo5p9AUA;
    public ImageView xINpNt2d;
    public TextView zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AXWzg4r eszJ2B0a(LayoutInflater layoutInflater, ViewGroup viewGroupParent, p418ni.MY3jR.InterfaceC2132MY3jR interfaceC2132MY3jR) {
            Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
            Intrinsics.checkNotNullParameter(viewGroupParent, "viewGroupParent");
            View viewInflate = layoutInflater.inflate(net.one97.paytm.passbook.VI3TfJlk.pass_payment_history_mapper_seeding, viewGroupParent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new AXWzg4r(viewInflate, interfaceC2132MY3jR);
        }

        public MY3jR() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AXWzg4r(View holderView, p418ni.MY3jR.InterfaceC2132MY3jR interfaceC2132MY3jR) {
        super(holderView);
        Intrinsics.checkNotNullParameter(holderView, "holderView");
        this.njNibPNp = holderView;
        this.vo5p9AUA = interfaceC2132MY3jR;
        this.gmzPK = (TextView) holderView.findViewById(net.one97.paytm.passbook.U080F.tvMapperTitle);
        this.zYD7SXW6 = (TextView) holderView.findViewById(net.one97.paytm.passbook.U080F.tvMapperSubtitle);
        this.xINpNt2d = (ImageView) holderView.findViewById(net.one97.paytm.passbook.U080F.ivMapperLogo);
    }

    public static final void sMxPLer(AXWzg4r aXWzg4r, Mg.JmXmcSi jmXmcSi, View view) {
        p418ni.MY3jR.InterfaceC2132MY3jR interfaceC2132MY3jR = aXWzg4r.vo5p9AUA;
        if (interfaceC2132MY3jR != null) {
            interfaceC2132MY3jR.onMapperItemClicked(((Mg.RFQ3AA8) jmXmcSi).getDeepLink());
        }
    }

    public final void bsO5Vo(final Mg.JmXmcSi uthItem) {
        Intrinsics.checkNotNullParameter(uthItem, "uthItem");
        Mg.RFQ3AA8 rfq3aa8 = (Mg.RFQ3AA8) uthItem;
        this.gmzPK.setText(rfq3aa8.getTitle());
        this.zYD7SXW6.setText(rfq3aa8.getSubTitle());
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
        Context context = this.xINpNt2d.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), rfq3aa8.getImageUrl(), null, 2, null), this.xINpNt2d, null, 2, null);
        this.njNibPNp.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.passbook.uthlisting.ui.viewholder.O5Z56VT6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AXWzg4r.sMxPLer(this.njNibPNp, uthItem, view);
            }
        });
    }
}
