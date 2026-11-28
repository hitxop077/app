package Wo;

import Io.MandateItem;
import Io.MandatePayee;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.upi.Gyx10a;
import net.one97.storefront.utils.SFConstants;
import p346l8.IjfY.LwAUqfUpxBRxY;
import q202qs6s.PH.pJAFbdR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 (2\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0003J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001d\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001e\u0010\u001bR\u0016\u0010!\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006*"}, d2 = {"LWo/RFQ3AA8;", "LDo/AAnYcst;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "LIo/HicDZW;", "zECWbFJ", "()LIo/HicDZW;", "", "wPmIc", "()I", "Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "LWo/LNd998w;", "mandateDeclineConfirmationCallback", "tGEOvI2", "(LWo/LNd998w;)V", "onDestroy", "Lnet/one97/paytm/upi/databinding/U080F;", "binding", "kizXFy", "(Lnet/one97/paytm/upi/databinding/U080F;)V", "zQo6G", "yhZm6", "ncaY0ovd", "njNibPNp", "LIo/HicDZW;", "mandateItem", "Lkotlin/Function0;", "vo5p9AUA", "Lkotlin/jvm/functions/Function0;", "onDeclineClicked", "gmzPK", "LWo/LNd998w;", "zYD7SXW6", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RFQ3AA8 extends Do.AAnYcst {

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public LNd998w mandateDeclineConfirmationCallback;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public MandateItem mandateItem;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Function0 onDeclineClicked;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements B7.RFQ3AA8 {
        public final /* synthetic */ RFQ3AA8 aXYSYCVY;
        public final /* synthetic */ net.one97.paytm.upi.databinding.U080F eszJ2B0a;

        public AAnYcst(net.one97.paytm.upi.databinding.U080F u080f, RFQ3AA8 rfq3aa8) {
            this.eszJ2B0a = u080f;
            this.aXYSYCVY = rfq3aa8;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            this.eszJ2B0a.vskcqLTQ.setText("");
            TextView nameInitials = this.eszJ2B0a.vskcqLTQ;
            Intrinsics.checkNotNullExpressionValue(nameInitials, "nameInitials");
            ZKBAd.eszJ2B0a(nameInitials);
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            MandatePayee payee;
            this.eszJ2B0a.fdmP9GD.setImageResource(net.one97.paytm.upi.HicDZW.paytm_blue);
            TextView nameInitials = this.eszJ2B0a.vskcqLTQ;
            Intrinsics.checkNotNullExpressionValue(nameInitials, "nameInitials");
            ZKBAd.osx7Pl0E(nameInitials);
            TextView textView = this.eszJ2B0a.vskcqLTQ;
            MandateItem mandateItemZECWbFJ = this.aXYSYCVY.zECWbFJ();
            textView.setText(ZTkvew3.egsKh(ZKBAd.dUI84((mandateItemZECWbFJ == null || (payee = mandateItemZECWbFJ.getPayee()) == null) ? null : payee.getUserName())));
        }
    }

    /* JADX INFO: renamed from: Wo.RFQ3AA8$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RFQ3AA8 eszJ2B0a(MandateItem mandateItem, LNd998w mandateDeclineConfirmationCallback) {
            Intrinsics.checkNotNullParameter(mandateItem, "mandateItem");
            Intrinsics.checkNotNullParameter(mandateDeclineConfirmationCallback, "mandateDeclineConfirmationCallback");
            RFQ3AA8 rfq3aa8 = new RFQ3AA8();
            Bundle bundle = new Bundle();
            bundle.putSerializable(MandateItem.class.getSimpleName(), mandateItem);
            rfq3aa8.setArguments(bundle);
            rfq3aa8.tGEOvI2(mandateDeclineConfirmationCallback);
            return rfq3aa8;
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: Wo.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0225RFQ3AA8 implements B7.RFQ3AA8 {
        public final /* synthetic */ RFQ3AA8 aXYSYCVY;
        public final /* synthetic */ net.one97.paytm.upi.databinding.U080F eszJ2B0a;

        public C0225RFQ3AA8(net.one97.paytm.upi.databinding.U080F u080f, RFQ3AA8 rfq3aa8) {
            this.eszJ2B0a = u080f;
            this.aXYSYCVY = rfq3aa8;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            this.eszJ2B0a.vskcqLTQ.setText("");
            TextView nameInitials = this.eszJ2B0a.vskcqLTQ;
            Intrinsics.checkNotNullExpressionValue(nameInitials, "nameInitials");
            ZKBAd.eszJ2B0a(nameInitials);
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            MandatePayee payee;
            this.eszJ2B0a.fdmP9GD.setImageResource(net.one97.paytm.upi.HicDZW.paytm_blue);
            TextView nameInitials = this.eszJ2B0a.vskcqLTQ;
            Intrinsics.checkNotNullExpressionValue(nameInitials, "nameInitials");
            ZKBAd.osx7Pl0E(nameInitials);
            TextView textView = this.eszJ2B0a.vskcqLTQ;
            MandateItem mandateItemZECWbFJ = this.aXYSYCVY.zECWbFJ();
            textView.setText(ZTkvew3.egsKh(ZKBAd.dUI84((mandateItemZECWbFJ == null || (payee = mandateItemZECWbFJ.getPayee()) == null) ? null : payee.getUserName())));
        }
    }

    public static final void eKMa02P(RFQ3AA8 rfq3aa8, View view) {
        rfq3aa8.dismiss();
    }

    public static final void nZA6mbkU(RFQ3AA8 rfq3aa8, View view) {
        LNd998w lNd998w;
        MandateItem mandateItemZECWbFJ = rfq3aa8.zECWbFJ();
        if (mandateItemZECWbFJ != null && (lNd998w = rfq3aa8.mandateDeclineConfirmationCallback) != null) {
            lNd998w.aB0u11(mandateItemZECWbFJ);
        }
        Function0 function0 = rfq3aa8.onDeclineClicked;
        if (function0 != null) {
            function0.invoke();
        }
        rfq3aa8.dismiss();
    }

    public final void kizXFy(net.one97.paytm.upi.databinding.U080F binding) {
        String strD3penA;
        MandatePayee payee;
        MandatePayee payee2;
        String userName;
        binding.zYD7SXW6.setOnClickListener(new View.OnClickListener() { // from class: Wo.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RFQ3AA8.eKMa02P(this.njNibPNp, view);
            }
        });
        TextView textView = binding.pz7TsV;
        MandateItem mandateItemZECWbFJ = zECWbFJ();
        textView.setText((mandateItemZECWbFJ == null || (payee2 = mandateItemZECWbFJ.getPayee()) == null || (userName = payee2.getUserName()) == null) ? null : ZKBAd.dUI84(userName));
        TextView textView2 = binding.dNE3s;
        int i10 = Gyx10a.upi_address_value;
        MandateItem mandateItemZECWbFJ2 = zECWbFJ();
        textView2.setText(getString(i10, (mandateItemZECWbFJ2 == null || (payee = mandateItemZECWbFJ2.getPayee()) == null) ? null : payee.getVpa()));
        TextView textView3 = binding.vo5p9AUA;
        MandateItem mandateItemZECWbFJ3 = zECWbFJ();
        if (Intrinsics.areEqual(mandateItemZECWbFJ3 != null ? mandateItemZECWbFJ3.getAmountRule() : null, "MAX")) {
            String string = getString(Gyx10a.upi_mandate_upto);
            MandateItem mandateItemZECWbFJ4 = zECWbFJ();
            String strZPJpxWz = net.one97.paytm.pluginupi.common.utils.VVpVRy.zPJpxWz(mandateItemZECWbFJ4 != null ? mandateItemZECWbFJ4.getAmount() : null);
            Intrinsics.checkNotNullExpressionValue(strZPJpxWz, "formatNumber(...)");
            strD3penA = string + " " + ExtensionsKt.d3penA(strZPJpxWz);
        } else {
            MandateItem mandateItemZECWbFJ5 = zECWbFJ();
            String strZPJpxWz2 = net.one97.paytm.pluginupi.common.utils.VVpVRy.zPJpxWz(mandateItemZECWbFJ5 != null ? mandateItemZECWbFJ5.getAmount() : null);
            Intrinsics.checkNotNullExpressionValue(strZPJpxWz2, "formatNumber(...)");
            strD3penA = ExtensionsKt.d3penA(strZPJpxWz2);
        }
        textView3.setText(strD3penA);
        binding.fdmP9GD.setCircularBorder(true, (int) getResources().getDimension(net.one97.paytm.upi.JQAVH.dimen_2dp));
        zQo6G(binding);
        binding.zigsCJW.setOnClickListener(new View.OnClickListener() { // from class: Wo.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RFQ3AA8.nZA6mbkU(this.njNibPNp, view);
            }
        });
        MandateItem mandateItemZECWbFJ6 = zECWbFJ();
        if (Intrinsics.areEqual(mandateItemZECWbFJ6 != null ? mandateItemZECWbFJ6.getType() : null, "ONETIME")) {
            UpiUtilsKT upiUtilsKT = UpiUtilsKT.eszJ2B0a;
            MandateItem mandateItemZECWbFJ7 = zECWbFJ();
            String strOFBLnx7 = upiUtilsKT.oFBLnx7(mandateItemZECWbFJ7 != null ? mandateItemZECWbFJ7.getValidityStartDate() : null);
            if (strOFBLnx7 == null) {
                MandateItem mandateItemZECWbFJ8 = zECWbFJ();
                strOFBLnx7 = ZTkvew3.wtGiK9b(mandateItemZECWbFJ8 != null ? mandateItemZECWbFJ8.getValidityStartDate() : null);
            }
            MandateItem mandateItemZECWbFJ9 = zECWbFJ();
            String strOFBLnx8 = upiUtilsKT.oFBLnx7(mandateItemZECWbFJ9 != null ? mandateItemZECWbFJ9.getValidityEndDate() : null);
            if (strOFBLnx8 == null) {
                MandateItem mandateItemZECWbFJ10 = zECWbFJ();
                strOFBLnx8 = ZTkvew3.wtGiK9b(mandateItemZECWbFJ10 != null ? mandateItemZECWbFJ10.getValidityEndDate() : null);
            }
            if (strOFBLnx7 != null && !StringsKt.isBlank(strOFBLnx7) && strOFBLnx8 != null && !StringsKt.isBlank(strOFBLnx8)) {
                TextView textView4 = binding.ca3iT;
                Intrinsics.checkNotNull(textView4);
                ZKBAd.osx7Pl0E(textView4);
                textView4.setText(getString(Gyx10a.upi_mandate_valid_to, strOFBLnx7, strOFBLnx8));
            }
            TextView amountTextView = binding.vo5p9AUA;
            Intrinsics.checkNotNullExpressionValue(amountTextView, "amountTextView");
            ExtensionsKt.sMxPLer(amountTextView, (int) getResources().getDimension(net.one97.paytm.upi.JQAVH.dimen_12dp));
        }
    }

    public final void ncaY0ovd(net.one97.paytm.upi.databinding.U080F binding) {
        MandatePayee payee;
        MandatePayee payee2;
        MandatePayee payee3;
        if (zECWbFJ() != null) {
            binding.i2VlO.setText(getString(Gyx10a.upi_payment_request_for));
            MandateItem mandateItemZECWbFJ = zECWbFJ();
            String userName = null;
            String imageUrl = (mandateItemZECWbFJ == null || (payee3 = mandateItemZECWbFJ.getPayee()) == null) ? null : payee3.getImageUrl();
            if (imageUrl != null && !StringsKt.isBlank(imageUrl)) {
                com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
                Context context = binding.fdmP9GD.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jROZ7qYn = mY3jR.eszJ2B0a(context).bJd1xA("TPAP_UPI", "/Automatic_Payment_create_Decline bottomsheet").aB0u11(Integer.valueOf(net.one97.paytm.upi.HicDZW.paytm_blue)).oZ7qYn();
                MandateItem mandateItemZECWbFJ2 = zECWbFJ();
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jROZ7qYn, (mandateItemZECWbFJ2 == null || (payee2 = mandateItemZECWbFJ2.getPayee()) == null) ? null : payee2.getImageUrl(), null, 2, null).gbFHS2(binding.fdmP9GD, new C0225RFQ3AA8(binding, this));
                return;
            }
            binding.fdmP9GD.setImageResource(net.one97.paytm.upi.HicDZW.paytm_blue);
            TextView nameInitials = binding.vskcqLTQ;
            Intrinsics.checkNotNullExpressionValue(nameInitials, "nameInitials");
            ZKBAd.osx7Pl0E(nameInitials);
            TextView textView = binding.vskcqLTQ;
            MandateItem mandateItemZECWbFJ3 = zECWbFJ();
            if (mandateItemZECWbFJ3 != null && (payee = mandateItemZECWbFJ3.getPayee()) != null) {
                userName = payee.getUserName();
            }
            textView.setText(ZTkvew3.egsKh(ZKBAd.dUI84(userName)));
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable(MandateItem.class.getSimpleName());
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.mandate.data.model.MandateItem");
            this.mandateItem = (MandateItem) serializable;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.onDeclineClicked = null;
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        net.one97.paytm.upi.databinding.U080F u080fEszJ2B0a = net.one97.paytm.upi.databinding.U080F.eszJ2B0a(view);
        Intrinsics.checkNotNullExpressionValue(u080fEszJ2B0a, "bind(...)");
        kizXFy(u080fEszJ2B0a);
    }

    public final void tGEOvI2(LNd998w mandateDeclineConfirmationCallback) {
        Intrinsics.checkNotNullParameter(mandateDeclineConfirmationCallback, "mandateDeclineConfirmationCallback");
        this.mandateDeclineConfirmationCallback = mandateDeclineConfirmationCallback;
    }

    @Override // Do.AAnYcst
    public int wPmIc() {
        return net.one97.paytm.upi.SFMiYa.bottom_sheet_mandate_decline_confirm;
    }

    public final MandateItem zECWbFJ() {
        MandateItem mandateItem = this.mandateItem;
        if (mandateItem == null) {
            return null;
        }
        if (mandateItem != null) {
            return mandateItem;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
        return null;
    }

    public final void zQo6G(net.one97.paytm.upi.databinding.U080F binding) {
        if (zECWbFJ() == null) {
            ncaY0ovd(binding);
            return;
        }
        MandateItem mandateItemZECWbFJ = zECWbFJ();
        if (mandateItemZECWbFJ == null || !mandateItemZECWbFJ.checkIsIpoTxn()) {
            ncaY0ovd(binding);
        } else {
            yhZm6(binding);
        }
    }

    public final void yhZm6(net.one97.paytm.upi.databinding.U080F binding) {
        String imageUrl;
        MandatePayee payee;
        MandatePayee payee2;
        if (zECWbFJ() != null) {
            binding.i2VlO.setText(getString(Gyx10a.ipo_payment_request_for));
            MandateItem mandateItemZECWbFJ = zECWbFJ();
            String userName = null;
            if (mandateItemZECWbFJ != null && (payee2 = mandateItemZECWbFJ.getPayee()) != null) {
                imageUrl = payee2.getImageUrl();
            } else {
                imageUrl = null;
            }
            if (imageUrl != null && !StringsKt.isBlank(imageUrl)) {
                com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
                Context context = binding.fdmP9GD.getContext();
                Intrinsics.checkNotNullExpressionValue(context, pJAFbdR.MCXkIIJrWhA);
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context).bJd1xA("TPAP_UPI", "/Automatic_Payment_create_Decline bottomsheet").aB0u11(Integer.valueOf(net.one97.paytm.upi.HicDZW.paytm_blue)).oZ7qYn(), imageUrl, null, 2, null).gbFHS2(binding.fdmP9GD, new AAnYcst(binding, this));
                return;
            }
            binding.fdmP9GD.setImageResource(net.one97.paytm.upi.HicDZW.paytm_blue);
            TextView textView = binding.vskcqLTQ;
            Intrinsics.checkNotNullExpressionValue(textView, LwAUqfUpxBRxY.hRmhhH);
            ZKBAd.osx7Pl0E(textView);
            TextView textView2 = binding.vskcqLTQ;
            MandateItem mandateItemZECWbFJ2 = zECWbFJ();
            if (mandateItemZECWbFJ2 != null && (payee = mandateItemZECWbFJ2.getPayee()) != null) {
                userName = payee.getUserName();
            }
            textView2.setText(ZTkvew3.egsKh(ZKBAd.dUI84(userName)));
        }
    }
}
